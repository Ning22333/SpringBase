package com.ning.mapper;

import com.ning.pojo.Emp;
import com.ning.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    /**
     * 批量插入员工工作经历信息
     * */
    void insertBatch(List<EmpExpr> exprList);
    /**
     * 批量删除员工工作经历信息
     * */
    void deleteByEmpIds(List<Integer> empids);

}
