package com.ning.mapper;

import com.ning.pojo.Emp;
import com.ning.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 操纵员工信息的接口
 **/
@Mapper
public interface EmpMapper {
    /**
     * 查询总记录数
     * */
    /**
     * 分页查询
     * */
    //@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id order by e.update_time desc")
    public List<Emp> list(EmpQueryParam empQueryParam);
    /**
     * 新增员工信息
     * */
    @Options(useGeneratedKeys = true,keyProperty = "id")//获得生成的主键，主键返回
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)"+
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    /**
     * 根据ids批量删除员工信息
     * 由于数据的不确定性因此需要使用动态sql
     * */
    void deleteByIds(List<Integer> ids);
    /***
     * 根据员工id查询员工信息
     */
    Emp getById(Integer id);
    /**
    * 根据id更新员工基本信息
    **/
    void updateById(Emp emp);
     /**
      *统计职工职位人数
      **/
     @MapKey("pos")
     List<Map<String, Object>> countEmpJobData();
    /**
     * 统计员工性别人数
     * */
    @MapKey("gender")
    List<Map<String, Object>> countEmpGenderData();
    /**
     * 员工登录
     * */
    @Select("select id,username,name,image from emp where username=#{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
