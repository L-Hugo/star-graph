package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.mapper.UserResultMapper;
import cn.itcast.star.graph.core.pojo.UserResult;
import cn.itcast.star.graph.core.service.UserResultService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
* <p>
* sg_user_result Service 接口实现
* </p>
*
* @author miukoo
* @since 2024-08-26 11:46:56
*/
@Service
@Transactional
@Slf4j
public class UserResultServiceImpl extends ServiceImpl<UserResultMapper, UserResult> implements UserResultService {

    @Override
    public void insertUserResult(ComfyuiTask task, List<String> urls) {
        // 记录生成结果
        List<UserResult> list = new ArrayList<>();
        for (String url : urls) {
            UserResult userResult = new UserResult();
            userResult.setUrl(url);
            userResult.setUserId(task.getUserId());
            userResult.setCollect(0);
            list.add(userResult);
        }
        this.saveBatch(list);
    }
}