package com.sky.handler;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import com.sky.result.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     *
     * @param ex 业务异常
     * @return 通用返回实例
     */
    @ExceptionHandler
    public Result<Object> exceptionHandler(BaseException ex) {
        log.warn("[exceptionHandler] error: {}", ex.getMessage());
        return Result.error(ResultCode.BIZ_ERROR.getCode(), ex.getMessage());
    }

}
