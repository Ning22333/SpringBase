package com.ning.springbootwebexamples.service;

import com.ning.springbootwebexamples.pojo.User;

import java.util.List;

public interface UserService {
    public List<User> findAll();
}
