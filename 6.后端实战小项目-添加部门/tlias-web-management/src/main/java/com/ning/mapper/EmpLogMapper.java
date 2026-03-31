package com.ning.mapper;

import com.ning.pojo.EmpLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Mapper
public interface EmpLogMapper {
    //REQUIRES_NEW:无论是否存在事务都会单独创建一个事务
    //REQUIRES_NEW事务存在则不创建事务，事务不存在才单独创建事务
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Insert("insert into emp_log (operate_time, info) values (#{operateTime}, #{info})")
    public void insert(EmpLog empLog);

}
