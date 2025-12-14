package com.example.employeemanagesystem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.employeemanagesystem.entity.Employee;
import com.example.employeemanagesystem.mapper.EmployeeMapper;
import com.example.employeemanagesystem.service.EmployeeService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService {

    @Override
    public List<Employee> listByDepartment(String department) {
        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Employee::getDepartment, department);
        return this.list(queryWrapper);
    }

    @Override
    public List<Employee> listByGender(String gender) {
        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Employee::getSex, gender);
        return this.list(queryWrapper);
    }

    @Override
    public List<Employee> listByPosition(String position) {
        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Employee::getPosition, position);
        return this.list(queryWrapper);
    }

    @Override
    public List<Employee> searchEmployees(String keyword) {
        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Employee::getName, keyword)
                .or().like(Employee::getDepartment, keyword)
                .or().like(Employee::getPosition, keyword);
        return this.list(queryWrapper);
    }

    @Override
    public boolean updateEmployeeSalary(Integer id, Integer salary) {
        Employee employee = new Employee();
        employee.setId(id.longValue());
        employee.setSalary(salary);
        return this.updateById(employee);
    }

    @Override
    public boolean updateEmployeePosition(Integer id, String position) {
        Employee employee = new Employee();
        employee.setId(id.longValue());
        employee.setPosition(position);
        return this.updateById(employee);
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        return this.getById(id.longValue());
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        // 更新员工信息
        boolean success = this.updateById(employee);
        if (success) {
            return this.getById(employee.getId());
        }
        return null;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        // 保存员工信息
        boolean success = this.save(employee);
        if (success) {
            return employee; // 保存后employee对象会有id值
        }
        return null;
    }

    @Override
    public Employee removeEmployee(Integer id) {
        // 先查询员工信息
        Employee employee = this.getById(id.longValue());
        if (employee != null) {
            // 逻辑删除
            boolean success = this.removeById(id.longValue());
            if (success) {
                return employee; // 返回被删除的员工信息
            }
        }
        return null;
    }
}