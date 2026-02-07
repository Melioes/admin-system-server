package com.example.demo.exception;

import com.example.demo.common.Result;
import lombok.extern.slf4j.Slf4j; // 💡 引入日志，实际开发必带
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j // 💡 自动生成 log 对象，方便记录错误
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 1. 专门捕获你手动抛出的业务异常 (ServiceException)
     * 比如：throw new ServiceException("账号密码错误")
     */
    @ExceptionHandler(ServiceException.class)
    public Result handleServiceException(ServiceException e) {
        // 业务异常通常不需要打印堆栈详情，只需要记录一下信息
        log.error("业务逻辑异常: {}", e.getMessage());
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 2. 捕获参数校验失败 (@Valid 产生的报错)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        log.warn("参数校验非法: {}", message);
        return Result.error(message);
    }

    /**
     * 3. 捕获其他所有未知的系统异常 (兜底)
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("系统运行崩溃: ", e);

        // 💡 增加一个判断：如果是我们手动抛出的运行时异常，把消息带出去
        if (e instanceof RuntimeException && e.getMessage() != null) {
            return Result.error(e.getMessage());
        }

        return Result.error("系统繁忙，请稍后再试");
    }
}