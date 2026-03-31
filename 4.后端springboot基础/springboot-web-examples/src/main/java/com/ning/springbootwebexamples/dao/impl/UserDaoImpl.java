package com.ning.springbootwebexamples.dao.impl;

import cn.hutool.core.io.IoUtil;
import com.ning.springbootwebexamples.dao.UserDao;
import com.ning.springbootwebexamples.pojo.User;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
@Component
public class UserDaoImpl implements UserDao {
    @Override
    public List<String> findAll() {
        //1.加载读取user.txt文件
        InputStream in=this.getClass().getClassLoader().getResourceAsStream("user.txt");
        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());
        return lines;
    }
}
