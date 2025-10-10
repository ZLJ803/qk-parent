package com.qk.management.handler;

import com.qk.common.Result;
import com.qk.common.exception.CommonException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author ZLJ
 * @date 2025/10/7 9:25
 * @Description
 */
@RestControllerAdvice
@Slf4j
@SuppressWarnings("all")
public class MyGlobalException {
    @ExceptionHandler(value = Exception.class)
    public Result handleException(Exception e){
        log.error("服务器异常:{}",e.getMessage());
        return Result.error("您的网络有问题，请稍后重试!");
    }

    @ExceptionHandler(value = CommonException.class)
    public Result handleCommonException(CommonException e){
        return Result.error(e.getMessage());
    }
}
