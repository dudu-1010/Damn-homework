
package com.example.employeemanagesystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.employeemanagesystem.mapper")  // 添加这行，指定Mapper接口的扫描路径
public class EmployeeManageSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManageSystemApplication.class, args);
    }
}