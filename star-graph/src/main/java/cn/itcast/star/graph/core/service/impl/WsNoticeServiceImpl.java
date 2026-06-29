package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.service.RedisService;
import cn.itcast.star.graph.core.service.UserFundRecordService;
import cn.itcast.star.graph.core.service.UserResultService;
import cn.itcast.star.graph.core.service.WsNoticeService;
import com.alibaba.fastjson2.JSON;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class WsNoticeServiceImpl implements WsNoticeService {

    public final static String COMFYUI_QUEUE_TOPIC = "/topic/messages";

    @Autowired
    SimpMessagingTemplate simpMessagingTemplate;
    @Autowired
    RedisService redisService;
    @Autowired
    UserResultService userResultService;
    @Autowired
    UserFundRecordService userFundRecordService;

    /**
     * 发送给对应用户
     * @param wsClientId
     * @param message
     */
    private void sendToUser(String wsClientId, String message){
        simpMessagingTemplate.convertAndSendToUser(wsClientId, COMFYUI_QUEUE_TOPIC, message);
    }

    /**
     * 发送给所有用户
     * @param message
     */
    private void sendToAll(String message){
        simpMessagingTemplate.convertAndSend( COMFYUI_QUEUE_TOPIC, message);
    }

    @Override
    public void sendProgress(String promptId, HashMap<String, Object> data) {
        ComfyuiTask task = redisService.getStartedTask(promptId);
        if(task!=null) {
            data.put("type","progress");
            sendToUser(task.getWsClientId(), JSON.toJSONString(data));
        }
    }

    @Override
    public void sendExecuted(String promptId, List<HashMap<String, Object>> images) {
        ComfyuiTask task = redisService.getStartedTask(promptId);
        if(task!=null) {
            // 记录生成结果
            List<String> urls = new ArrayList<>();
            for (HashMap image : images) {
                urls.add( String.format("http://localhost:8188/view?filename=%s&type=%s&&subfolder=%s",image.get("filename"),image.get("type"),image.get("subfolder")));
            }
            HashMap<String, Object> temp = new HashMap<>();
            temp.put("type","imageResult");
            temp.put("urls",urls);
            sendToUser(task.getWsClientId(), JSON.toJSONString(temp));
            userResultService.insertUserResult(task,urls);
            userFundRecordService.pointsDeduction(task.getUserId(), task.getSize());
        }
    }

    @Override
    public void sendError(String promptId, HashMap<String, Object> data) {
        ComfyuiTask task = redisService.getStartedTask(promptId);
        if(task!=null) {
            data.put("type","execution_error");
            sendToUser(task.getWsClientId(), JSON.toJSONString(data));
            userFundRecordService.freezeReturn(task.getUserId(), task.getSize());
        }
    }
}
