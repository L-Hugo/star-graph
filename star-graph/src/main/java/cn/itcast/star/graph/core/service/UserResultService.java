package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.pojo.UserResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* <p>
* sg_user_result Service 接口
* </p>
*
* @author miukoo
* @since 2024-08-26 11:46:31
*/
public interface UserResultService extends IService<UserResult> {
    void insertUserResult(ComfyuiTask task,List<String> urls);
}