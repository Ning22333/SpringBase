package com.ning.mapper;

import com.ning.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper//应用程序在运行时，会自动的为该接口创建一个实现类对象，并且会自动将该实现类传入IOC容器
public interface UserMapper {
    //返回值会自动封装至List<User>对象中
//    @Select("select * from user")
    public List<User> findAll();
    //删除指定内容
    /**
     * 删除用户信息
     * @param id */
    @Select("delete from user where id =#{id}")
    public void deleteById(Integer id);
    @Select("insert into user(username, password, name, age) values(#{username},#{password},#{name},#{age})")
    public void insert(String username, String password, String name, int age);
}
