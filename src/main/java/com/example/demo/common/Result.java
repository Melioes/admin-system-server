package com.example.demo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> { // 1. 类定义带泛型
    private Integer code;
    private String msg;
    private T data;      // 2. data 类型改为 T，而不是 Object

    // --- 成功系列方法 ---

    // 💡 关键：静态方法必须声明自己的泛型标识 <T>
    public static <T> Result<T> success() {
        return new Result<>(200, "success", null);
    }

    public static <T> Result<T> success(String msg) {
        return new Result<>(200, msg, null);
    }

    // 💡 这里传入什么类型的数据，Result 就会自动推导为该类型的泛型
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // --- 失败系列方法 ---

    public static <T> Result<T> error(String msg) {
        return new Result<>(400, msg, null);
    }

    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }
}