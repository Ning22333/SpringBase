package com.ning.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ning.mapper.EmpExprMapper;
import com.ning.mapper.EmpMapper;
import com.ning.pojo.*;
import com.ning.service.EmpLogService;
import com.ning.service.EmpService;
import com.ning.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;//事务行为受事务管理，事务管理应该分设至服务层
    /**
     * 原始分页查询
     * */
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //1.调用mapper接口，查询总记录数
//        Long total=empMapper.count();
//        //2.调用mapper接口，查询结果列表
//        Integer start=(page-1)*pageSize;
//        List<Emp> rows=empMapper.list(start,pageSize);
//        //3.封装结果
//        return new PageResult<Emp>(total,rows);
//    }
    /**
     * PageHelper分页查询
     * 注意事项：
     * 1.定义的SQL语句结尾不能有分号
     * 2.PageHelper仅仅能对紧跟在后面的第一个查询语句进行分页处理
     * */
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //2.执行查询
        List<Emp> empList=empMapper.list(empQueryParam);
        //3.解析查询结果，并封装
        Page<Emp> p=(Page<Emp>)empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }
    @Transactional(rollbackFor = {Exception.class})//事务管理，同时避免触发异常导致数据一致性和完整性被破坏
    @Override
    public void save(Emp emp) {
        //1.保存员工基本信息
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        //2.保存员工工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            //遍历集合，为empId赋值
            System.out.println(emp.getId());
            exprList.forEach(empExpr->{
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }
        //3.记录操作日志
        //若未单独添加事务，则该操作会自动添加至上层事务中，导致只有成功才能添加日志，失误则不能添加日志，解决方法：当前操作添加至另一事务中
        EmpLog empLog=new EmpLog(null,LocalDateTime.now(),"新增员工:"+emp);
        empLogService.insertLog(empLog);
    }
    //一个业务中多次操作数据库需要用事务管理
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        //1.批量删除员工基本信息
        empMapper.deleteByIds(ids);
        //2.批量删除员工的工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {

        return empMapper.getById(id);
    }
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1.根据ID修改员工的基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2.根据ID修改员工的工作经历信息
        //2.1根据ID先删除原来工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //2.2后修改
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr->{empExpr.setEmpId(emp.getId());});
            empExprMapper.insertBatch(exprList);
        }
    }
    /**
     * 员工登录
     * */
    @Override
    public LoginInfo login(Emp emp) {
        //1.调用mapper接口，根据用户名和密码查询员工信息
        Emp e=empMapper.selectByUsernameAndPassword(emp);
        //2. 判断是否存在员工，若存在则组装登录成功信息
        if(e!=null){
            log.info("登录成功，员工信息：{}",e);
            Map<String,Object> claims=new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            //生成JWT令牌
            String s = JwtUtils.GenerateToken(claims);
            System.out.println(s);
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),s);
        }
        //3.不存在，返回null
        return null;
    }
}
