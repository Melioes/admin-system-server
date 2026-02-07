package com.example.demo.exception;

import lombok.Getter;

/**
 * 自定义业务异常类
 */
@Getter
public class ServiceException extends RuntimeException {
    private final Integer code;

    // 💡 默认构造：通常用于业务逻辑报错，给 400 (Bad Request) 更专业
    public ServiceException(String message) {
        super(message);
        this.code = 400;
    }

    // 💡 全参构造：用于需要特定错误码的场景
    public ServiceException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}