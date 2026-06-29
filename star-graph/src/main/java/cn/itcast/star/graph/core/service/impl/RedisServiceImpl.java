package cn.itcast.star.graph.core.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.service.RedisService;
import com.alibaba.fastjson2.JSON;
import org.redisson.api.RLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisServiceImpl implements RedisService {

    private final static String TASK_KEY_PREFIX = "task_";
    private final static String DISTRIBUTED_ID_KEY = "DISTRIBUTED_ID";
    private final static String DISTRIBUTED_QUEUE_KEY = "DISTRIBUTED_QUEUE";
    private final static String RUN_TASK_KEY = "run_task_";

    @Autowired
    StringRedisTemplate stringRedisTemplate;

    @Override
    public ComfyuiTask addQueueTask(ComfyuiTask comfyuiTask) {
        Long idx = stringRedisTemplate.opsForValue().increment(DISTRIBUTED_ID_KEY);
        comfyuiTask.setIndex(idx);
        // 添加任务数据
        stringRedisTemplate.opsForValue().set(String.format("%s%s",TASK_KEY_PREFIX,comfyuiTask.getId()), JSON.toJSONString(comfyuiTask));
        // 压入队列
        stringRedisTemplate.opsForZSet().add(DISTRIBUTED_QUEUE_KEY,comfyuiTask.getId(),idx);
        return comfyuiTask;
    }

    @Override
    public boolean hasQueueTask() {
        return stringRedisTemplate.opsForZSet().size(DISTRIBUTED_QUEUE_KEY)>0;
    }

    @Override
    public ComfyuiTask canelTask(String tempId) {

        boolean isDel = stringRedisTemplate.opsForZSet().remove(DISTRIBUTED_QUEUE_KEY, tempId)>0;
        if(isDel){
            String json = stringRedisTemplate.opsForValue().getAndDelete(String.format("%s%s", TASK_KEY_PREFIX, tempId));
            if(StrUtil.isNotEmpty(json)){
                ComfyuiTask comfyuiTask = JSON.parseObject(json, ComfyuiTask.class);
                return comfyuiTask;
            }
        }

        return null;
    }

    @Override
    public ComfyuiTask popQueueTask() {
        Long size = stringRedisTemplate.opsForZSet().size(DISTRIBUTED_QUEUE_KEY);
        if(size>0) {
            ZSetOperations.TypedTuple<String> task = stringRedisTemplate.opsForZSet().popMin(DISTRIBUTED_QUEUE_KEY);
            if (task != null) {
                String value = task.getValue();
                String json = stringRedisTemplate.opsForValue().getAndDelete(String.format("%s%s", TASK_KEY_PREFIX, value));
                if (StrUtil.isNotEmpty(json)) {
                    ComfyuiTask comfyuiTask = JSON.parseObject(json, ComfyuiTask.class);
                    return comfyuiTask;
                }
            }
        }
        return null;
    }

    @Override
    public void addStartedTask(String promptId, ComfyuiTask task) {
        stringRedisTemplate.opsForValue().set(String.format("%s%s", RUN_TASK_KEY, promptId), JSON.toJSONString(task), Duration.ofMinutes(10));
    }

    @Override
    public ComfyuiTask getStartedTask(String promptId) {
        String json = stringRedisTemplate.opsForValue().get(String.format("%s%s", RUN_TASK_KEY, promptId));
        if(json!=null){
            return JSON.parseObject(json,ComfyuiTask.class);
        }
        return null;
    }

}
