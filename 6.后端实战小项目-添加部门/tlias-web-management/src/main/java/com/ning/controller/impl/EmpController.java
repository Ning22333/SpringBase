package com.ning.controller.impl;

import com.ning.pojo.Emp;
import com.ning.pojo.EmpQueryParam;
import com.ning.pojo.PageResult;
import com.ning.pojo.Result;
import com.ning.service.EmpService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * 管理员工信息
 * */
@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController{
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(EmpQueryParam empQueryParam)
    {
        log.info("分页查询：{}",empQueryParam);
        PageResult<Emp> pageResult =empService.page(empQueryParam);
        return Result.success(pageResult);
    }
    /**
     * 新增员工
     * */
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工：{}",emp);
        empService.save(emp);
        return Result.success();
    }
    /**
     * 删除员工
     * */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工：{}",ids);
        empService.delete(ids);
        return Result.success();
    }
    /**
     * 根据id查询员工信息-List
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据ID查询员工信息：{}",id);
        Emp emp=empService.getInfo(id);
        return Result.success(emp);
    }
    /**
     * 修改员工
     * */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工：{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
