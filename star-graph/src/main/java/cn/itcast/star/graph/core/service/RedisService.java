package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;

public interface RedisService {

    public ComfyuiTask addQueueTask(ComfyuiTask comfyuiTask);

    public ComfyuiTask popQueueTask();

    void addStartedTask(String promptId, ComfyuiTask task);

    ComfyuiTask getStartedTask(String promptId);

    boolean hasQueueTask();

    ComfyuiTask canelTask(String tempId);
}
