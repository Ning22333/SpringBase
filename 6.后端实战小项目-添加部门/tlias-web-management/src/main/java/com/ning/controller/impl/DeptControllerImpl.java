package com.ning.controller.impl;

import com.ning.pojo.Dept;
import com.ning.pojo.Emp;
import com.ning.pojo.Result;
import com.ning.service.DeptService;
import com.ning.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class DeptControllerImpl {
    //private static Logger logger= LoggerFactory.getLogger(DeptControllerImpl.class);
    @Autowired
    private DeptService deptService;
    //    @RequestMapping(value = "depts",method = RequestMethod.GET)
    @GetMapping("depts")
    public Result list(){
        log.debug("查询全部部门数据");
//        System.out.println("查询全部部门数据");
        List<Dept> deptList= deptService.findAll();
        return Result.success(deptList);
    }
//    /**
//     * 删除部门-1
//     * @RequestParam该参数必须传递否则报错（默认require为true）
//     * */
//    @DeleteMapping("depts")
//    public Result delete(@RequestParam(value = "id",required = false) Integer deptId ){
//        System.out.println("根据ID删除部门"+deptId);
//        return Result.success();
//    }
    /**
     * 删除部门-2省略RequestParam（前端传递的请求参数名与服务器方法形参名一致）
     * */
    @DeleteMapping("depts")
    public Result delete(Integer id){
        log.debug("根据ID删除部门{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    /**
     * 添加部门
     * */
    @PostMapping("depts")
    public Result add(@RequestBody Dept dept){
        log.debug("添加部门{}",dept);
        deptService.add(dept);
        return Result.success();
    }
    /**
     *查询部门
     * */
    @GetMapping("depts/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.debug("根据ID查询部门：{}",id);
        Dept dept=deptService.getById(id);
        return Result.success(dept);
    }
    /**
     * 修改部门数据
     *
     * */
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        log.debug("修改部门：{}",dept);
        deptService.update(dept);
        return Result.success();
    }

}
