package cn.itcast.star.graph;

import cn.hutool.crypto.digest.BCrypt;
import cn.itcast.star.graph.core.pojo.User;
import cn.itcast.star.graph.core.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserAddTest {

    @Autowired
    UserService userService;

    @Test
    public void addUser() {
        User user = new User();
        user.setId(1L);
        user.setMobile("15210307233");
        user.setPassword(BCrypt.hashpw("admin"));
        user.setUsername("admin");
        user.setStatus(1);
        user.setGender(1);
        user.setEmail("admin@126.com");
        user.setNickname("Admin");
        user.setVipLevel(1);
        userService.save(user);
    }

    @Test
    public void addUser2() {
        User user = new User();
        user.setId(2L);
        user.setMobile("15210307231");
        user.setPassword(BCrypt.hashpw("miukoo"));
        user.setUsername("miukoo");
        user.setStatus(1);
        user.setGender(1);
        user.setEmail("miukoo@126.com");
        user.setNickname("Miukoo");
        user.setVipLevel(1);
        userService.save(user);
    }
}
