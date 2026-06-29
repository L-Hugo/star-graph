package cn.itcast.star.graph.core.service.impl;

import cn.hutool.core.date.DateTime;
import cn.itcast.star.graph.comfyui.client.pojo.MessageBase;
import cn.itcast.star.graph.core.job.RunTaskJob;
import cn.itcast.star.graph.core.service.ComfyuiMessageService;
import cn.itcast.star.graph.core.service.WsNoticeService;
import org.redisson.api.RSemaphore;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class ComfyuiMessageServiceImpl implements ComfyuiMessageService {

    @Autowired
    WsNoticeService wsNoticeService;
    @Autowired
    RedissonClient redissonClient;

    @Override
    public void handleMessage(MessageBase messageBase) {
        if("progress".equals(messageBase.getType())){
            handleProgress(messageBase);
        }else if("executed".equals(messageBase.getType())){
            handleExecuted(messageBase);
        }else if("execution_error".equals(messageBase.getType())){
            handleError(messageBase);
        }else if("status".equals(messageBase.getType())){
            handleStatus(messageBase);
        }else if("execution_start".equals(messageBase.getType())){
        }
    }

    private void handleStatus(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        HashMap<String, Object> status = (HashMap<String, Object>) data.get("status");
        HashMap<String, Object> execInfonfo = (HashMap<String, Object>) status.get("exec_info");
        Integer queueRemaining = (Integer) execInfonfo.get("queue_remaining");
        if(queueRemaining==0) {
            RSemaphore semaphore = redissonClient.getSemaphore(RunTaskJob.TASK_RUN_SEMAPHORE);
            semaphore.release();
            System.out.println(DateTime.now() + "\t\t释放许可数量" + semaphore.availablePermits());
        }
    }

    private void handleError(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        String promptId = (String) data.get("prompt_id"); // 任务ID
        wsNoticeService.sendError(promptId,data);
    }

    private void handleExecuted(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        String promptId = (String) data.get("prompt_id"); // 任务ID
        HashMap<String, Object> output = (HashMap<String, Object>) data.get("output");
        List<HashMap<String, Object>> images = (List<HashMap<String, Object>>) output.get("images");
        wsNoticeService.sendExecuted(promptId,images);
    }

    private void handleProgress(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        String promptId = (String) data.get("prompt_id"); // 任务ID
        wsNoticeService.sendProgress(promptId,data);
    }

}
