package com.example.employeemanagesystem.controller;

import com.example.employeemanagesystem.entity.Employee;
import com.example.employeemanagesystem.service.EmployeeService;
import com.example.employeemanagesystem.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api") // 添加统一的API前缀
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees")
    public Result<List<Employee>> list() {
        List<Employee> employeeList = employeeService.list();
        Result<List<Employee>> r = new Result<>();
        return r.success("查询所有员工信息成功!", employeeList);
    }

    @GetMapping("/employees/department/{department}")
    public Result<List<Employee>> listByDepartment(@PathVariable String department) {
        List<Employee> employeeList = employeeService.listByDepartment(department);
        Result<List<Employee>> r = new Result<>();
        return r.success("查询部门员工信息成功!", employeeList);
    }

    @GetMapping("/employees/position/{position}")
    public Result<List<Employee>> listByPosition(@PathVariable String position) {
        List<Employee> employeeList = employeeService.listByPosition(position);
        Result<List<Employee>> r = new Result<>();
        return r.success("查询职位员工信息成功!", employeeList);
    }

    @GetMapping("/employees/search")
    public Result<List<Employee>> searchEmployees(@RequestParam String keyword) {
        List<Employee> employeeList = employeeService.searchEmployees(keyword);
        Result<List<Employee>> r = new Result<>();
        return r.success("搜索员工信息成功!", employeeList);
    }

    @PostMapping("/employees")
    public Result<Employee> addEmployee(@RequestBody Employee employee) {
        Result<Employee> r = new Result<>();
        Employee e = employeeService.saveEmployee(employee);
        if (e != null) {
            return r.success("新增员工信息成功！", e);
        } else {
            return r.error("新增员工信息失败！");
        }
    }

    @GetMapping("/employees/{id}")
    public Result<Employee> getEmployee(@PathVariable("id") Integer id) {
        Result<Employee> r = new Result<>();
        Employee e = employeeService.getEmployeeById(id);
        if (e != null) {
            return r.success("通过id获取员工信息成功！", e);
        } else {
            return r.error("员工不存在！");
        }
    }

    @PutMapping("/employees/{id}")
    public Result<Employee> updateEmployee(@PathVariable("id") Integer id, @RequestBody Employee employee) {
        Result<Employee> r = new Result<>();
        // 确保id一致
        employee.setId(id.longValue());
        Employee newEmployee = employeeService.updateEmployee(employee);
        if (newEmployee != null) {
            return r.success("修改员工信息成功！", newEmployee);
        } else {
            return r.error("修改员工信息失败！");
        }
    }

    @DeleteMapping("/employees/{id}")
    public Result<Employee> deleteEmployee(@PathVariable("id") Integer id) {
        Result<Employee> result = new Result<>();
        Employee employee = employeeService.removeEmployee(id);
        if (employee != null) {
            return result.success("删除员工信息成功！", employee);
        } else {
            return result.error("删除员工信息失败！");
        }
    }

    @PutMapping("/employees/{id}/salary")
    public Result<String> updateSalary(@PathVariable("id") Integer id, @RequestParam Integer salary) {
        Result<String> result = new Result<>();
        boolean success = employeeService.updateEmployeeSalary(id, salary);
        if (success) {
            return result.success("更新员工薪资成功！", null);
        } else {
            return result.error("更新员工薪资失败！");
        }
    }

    @PutMapping("/employees/{id}/position")
    public Result<String> updatePosition(@PathVariable("id") Integer id, @RequestParam String position) {
        Result<String> result = new Result<>();
        boolean success = employeeService.updateEmployeePosition(id, position);
        if (success) {
            return result.success("更新员工职位成功！", null);
        } else {
            return result.error("更新员工职位失败！");
        }
    }
}