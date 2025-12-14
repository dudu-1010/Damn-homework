package com.example.employeemanagesystem.util;

public class Result<T> {
    private Integer code;
    private String message;
    private T data;

    // 成功状态码
    public static final Integer SUCCESS_CODE = 200;
    // 错误状态码
    public static final Integer ERROR_CODE = 500;
    // 未授权状态码
    public static final Integer UNAUTHORIZED_CODE = 401;
    // 禁止访问状态码
    public static final Integer FORBIDDEN_CODE = 403;
    // 未找到状态码
    public static final Integer NOT_FOUND_CODE = 404;

    // 构造方法
    public Result() {
    }

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // 成功方法（带数据）
    public Result<T> success(String message, T data) {
        this.code = SUCCESS_CODE;
        this.message = message;
        this.data = data;
        return this;
    }

    // 成功方法（不带数据）
    public Result<T> success(String message) {
        this.code = SUCCESS_CODE;
        this.message = message;
        return this;
    }

    // 失败方法
    public Result<T> error(String message) {
        this.code = ERROR_CODE;
        this.message = message;
        return this;
    }

    // 失败方法（带错误码）
    public Result<T> error(Integer code, String message) {
        this.code = code;
        this.message = message;
        return this;
    }

    // 静态工厂方法 - 成功
    public static <T> Result<T> successResult(String message, T data) {
        return new Result<>(SUCCESS_CODE, message, data);
    }

    public static <T> Result<T> successResult(String message) {
        return new Result<>(SUCCESS_CODE, message, null);
    }

    // 静态工厂方法 - 失败
    public static <T> Result<T> errorResult(String message) {
        return new Result<>(ERROR_CODE, message, null);
    }

    public static <T> Result<T> errorResult(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    // 快速判断是否成功
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(this.code);
    }

    // getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}