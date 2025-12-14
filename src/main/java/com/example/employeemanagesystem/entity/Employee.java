package com.example.employeemanagesystem.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("employee")
public class Employee {
    /**
     * 物理主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;  // 改为 Long 类型，对应数据库的 BIGINT

    /**
     * 员工编号，业务主键
     */
    private Integer number;

    /**
     * 员工姓名
     */
    private String name;

    /**
     * 部门
     */
    private String department;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 性别
     */
    private String sex;

    /**
     * 薪水
     */
    private Integer salary;

    /**
     * 职位
     */
    private String position;

    /**
     * 逻辑删除字段（1-已删除，0-未删除）
     */
    @TableLogic
    private Integer deleted = 0;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}