package com.ning.service;

import com.ning.pojo.Emp;
import com.ning.pojo.EmpQueryParam;
import com.ning.pojo.LoginInfo;
import com.ning.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);
/**
 * 添加员工信息
 * */
    void save(Emp emp);
/**
 * 删除员工信息
 * */
    void delete(List<Integer> ids);
/**
 * 根据ID查询员工信息
 * */
    Emp getInfo(Integer id);
/**
 * 根据查询的员工信息进行修改
 * */
    void update(Emp emp);
/**
 * 员工登录
 * */
    LoginInfo login(Emp emp);
}
