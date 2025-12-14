package com.example.employeemanagesystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TestApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(EmployeeManageSystemApplication.class, args);

        // 打印所有Bean
        String[] beanNames = context.getBeanDefinitionNames();
        System.out.println("=== Spring Beans ===");
        for (String beanName : beanNames) {
            System.out.println(beanName);
        }
        System.out.println("=== Total Beans: " + beanNames.length + " ===");
    }
}