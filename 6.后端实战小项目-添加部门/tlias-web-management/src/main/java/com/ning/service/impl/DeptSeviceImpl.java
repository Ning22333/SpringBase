package com.ning.service.impl;

import com.ning.mapper.DeptMapper;
import com.ning.pojo.Dept;
import com.ning.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptSeviceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    public void add(Dept dept) {
        //补全基本属性
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }
    /**
     * 根据id查询部门信息*/
    @Override
    public Dept getById(Integer id){
        return deptMapper.getById(id);
    }

    @Override
    public void update(Dept dept) {
        //1.补全部门信息
        dept.setUpdateTime(LocalDateTime.now());
        //2.更新部门数据
        deptMapper.update(dept);
    }

}
