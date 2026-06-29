package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.core.dto.request.UserLoginReqDTO;
import cn.itcast.star.graph.core.dto.respone.UserLoginResDTO;
import cn.itcast.star.graph.core.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.coyote.BadRequestException;

/**
* <p>
* sg_user Service 接口
* </p>
*
* @author miukoo
* @since 2024-08-12 09:59:06
*/
public interface UserService extends IService<User> {

    UserLoginResDTO loginByPassword(UserLoginReqDTO userLoginReqDTO) throws BadRequestException;
}