package com.example.employeemanagesystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.employeemanagesystem.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {
    // 基础CRUD操作已由BaseMapper提供
    // 可以在此添加自定义查询方法
}