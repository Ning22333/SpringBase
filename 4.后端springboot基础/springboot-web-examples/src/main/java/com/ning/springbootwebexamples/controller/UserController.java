package com.ning.springbootwebexamples.controller;

import cn.hutool.core.io.IoUtil;
import com.ning.springbootwebexamples.pojo.User;
import com.ning.springbootwebexamples.service.UserService;
import com.ning.springbootwebexamples.service.impl.UserServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户信息的请求处理类
 * */
@RestController//@ResponseBody->作用：将controller返回值直接作为响应体的数据直接响应；返回值是对象或集合就会转换为json格式
public class UserController {
    //2.Qualifier指定注入
//    @Qualifier("userServiceImpl2")
//    @Autowired
//    //1.属性注入
//    UserService userService;
    //3.Resource(name="")
    @Resource(name="userServiceImpl")
    UserService userService;
    //2. 构造注入
//    UserService userService;
//    @Autowired
//    public UserController(UserService userService) {
//        this.userService = userService;
//    }
    //3.setter注入
//    private UserService userService;
//    @Autowired
//    public void setUserService(UserService userService) {
//        this.userService = userService;
//    }

    @RequestMapping("/list")
    public List<User> list(){
        List<User> userlist=userService.findAll();
        //3.返回数据（json）
        System.out.println(userlist);
        return userlist;
    }
}
