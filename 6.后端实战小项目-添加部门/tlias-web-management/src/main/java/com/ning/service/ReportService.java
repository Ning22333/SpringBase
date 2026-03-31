package com.ning.service;

import com.ning.mapper.EmpMapper;
import com.ning.pojo.JobOption;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

public interface ReportService {
    /**
     * 统计员工职位人数
     * */
    JobOption getEmpJobData();
    /**
     * 统计员工性别人数
     * */
    List<Map<String, Object>> getEmpGenderData();
}
