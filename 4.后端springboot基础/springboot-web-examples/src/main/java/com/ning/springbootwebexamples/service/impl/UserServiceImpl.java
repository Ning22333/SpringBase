package com.ning.springbootwebexamples.service.impl;

import com.ning.springbootwebexamples.dao.UserDao;
import com.ning.springbootwebexamples.dao.impl.UserDaoImpl;
import com.ning.springbootwebexamples.pojo.User;
import com.ning.springbootwebexamples.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
//若有多个注入对象，解决方式有如下三种
////1.Primary
//@Primary
@Component
public class UserServiceImpl implements UserService {
    @Autowired
    UserDao userDao;
    @Override
    public List<User> findAll() {
        List<String> lines = userDao.findAll();
        //2.解析用户信息，封装user对象-》list
        List<User> userlist = lines.stream().map(line -> {
            String[] split = line.split(",");
            Integer id = Integer.parseInt(split[0]);
            String username = split[1];
            String password = split[2];
            String name = split[3];
            Integer age = Integer.parseInt(split[4]);
            LocalDateTime updateTime = LocalDateTime.parse(split[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id+20, username, password, name, age, updateTime);
        }).toList();
        return userlist;
    }
}
