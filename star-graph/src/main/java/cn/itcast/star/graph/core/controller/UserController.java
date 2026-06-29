package cn.itcast.star.graph.core.controller;

import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.request.UserLoginReqDTO;
import cn.itcast.star.graph.core.dto.respone.UserLoginResDTO;
import cn.itcast.star.graph.core.service.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
* <p>
* sg_user 控制器实现
* </p>
*
* @author miukoo
* @since 2024-08-12 09:59:06
*/
@RestController
@RequestMapping("/api/1.0/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<UserLoginResDTO> login(@RequestBody @Validated UserLoginReqDTO userLoginReqDTO) throws BadRequestException {
        return Result.ok(userService.loginByPassword(userLoginReqDTO));
    }

}
