package com.ning.springbootwebexamples.dao;

import com.ning.springbootwebexamples.pojo.User;

import java.util.List;

public interface UserDao {
    public List<String> findAll();
}
