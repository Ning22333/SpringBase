package com.ning.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Data
public class EmpQueryParam {
    private Integer page=1;//页码
    private Integer pageSize=10;//每页展示的记录数
    private String name;//姓名
    private Integer gender;//性别
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    //入职时间-开始
    private LocalDate begin;
    //入职时间-结束
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private LocalDate end;

}
