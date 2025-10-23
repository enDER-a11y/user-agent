package com.yupi.usercenter.service;
import java.util.Date;

import com.yupi.usercenter.model.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * 用户服务测试
 */
@SpringBootTest
class UserServiceTest {

    @Resource
    private UserService userService;
    @Test
    public void testAddUser(){
        User user=new User();
        user.setUsername("yupi");
        user.setUserAccount("123");
        user.setAvatarUrl("\"C:\\Users\\chenny\\OneDrive\\桌面\\新建文件夹\\图片\\1.jpg\"");
        user.setGender(0);
        user.setUserPassword("456");
        user.setPhone("789");
        user.setEmail("124");
        user.setUserStatus(0);
        boolean result = userService.save(user);
        System.out.println(user.getId());
        Assertions.assertTrue(result);
    }

//    @Test
//    void userRegister() {
//        long result = userService.userRegister("yupi", "", "123456");
//        Assertions.assertEquals(-1,result);
//        long result1 = userService.userRegister("yupi", "123456789", "123456789");
//        Assertions.assertTrue(result1>0);
//    }
}