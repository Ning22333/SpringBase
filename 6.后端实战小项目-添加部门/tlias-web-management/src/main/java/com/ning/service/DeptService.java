package com.ning.service;

import com.ning.pojo.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 查询部门的所有数据
     * */
    List<Dept> findAll();
    /**
     * 根据ID删除部门
     * */
    void deleteById(Integer id);

    void add(Dept dept);
    /**
     * 根据id查询部门信息*/
    Dept getById(Integer id);
    /**
     * 修改部门信息
     * */
    void update(Dept dept);
}
