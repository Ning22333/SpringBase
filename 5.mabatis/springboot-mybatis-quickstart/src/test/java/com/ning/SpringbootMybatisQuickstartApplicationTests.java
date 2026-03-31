package com.ning;

import com.ning.mapper.UserMapper;
import com.ning.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest//SpringBoot单元测试的注解 - 当前测试类的测试方法运行时，会启动springboot项目
class SpringbootMybatisQuickstartApplicationTests {
    @Autowired
    private UserMapper userMapper;
    @Test
    public void testfindAll() {
        List<User> all = userMapper.findAll();
        all.forEach(user -> System.out.println(user));
    }
    /**
     * 测试删除方法*/
    @Test
    public void testfindById() {
        userMapper.deleteById(5);
    }
    @Test
    public void testinsert() {
        userMapper.insert("zh","12","z",18);
    }
}
