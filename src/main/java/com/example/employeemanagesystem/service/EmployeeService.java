package com.example.employeemanagesystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.employeemanagesystem.entity.Employee;
import java.util.List;

public interface EmployeeService extends IService<Employee> {
    // 原有的方法可以保留，或者使用IService的默认方法

    // 新增自定义业务方法
    List<Employee> listByDepartment(String department);

    List<Employee> listByGender(String gender);

    List<Employee> listByPosition(String position);

    List<Employee> searchEmployees(String keyword);

    boolean updateEmployeeSalary(Integer id, Integer salary);

    boolean updateEmployeePosition(Integer id, String position);

    // 注意：由于继承了IService，以下方法已经包含在IService中：
    // List<Employee> list(); // 对应IService的list()
    // Employee getById(Serializable id); // 注意：参数类型需要改为Serializable
    // boolean updateById(Employee entity); // 返回类型是boolean
    // boolean save(Employee entity); // 返回类型是boolean
    // boolean removeById(Serializable id); // 返回类型是boolean

    // 为了兼容原接口，可以添加以下适配方法
    Employee getEmployeeById(Integer id);

    Employee updateEmployee(Employee employee);

    Employee saveEmployee(Employee employee);

    Employee removeEmployee(Integer id);
}