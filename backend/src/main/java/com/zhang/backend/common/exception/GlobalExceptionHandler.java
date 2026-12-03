package com.zhang.backend.common.exception;

import com.zhang.backend.common.result.Result;
import com.zhang.backend.common.result.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(BusinessException e) {
        return ResponseEntity.status(e.getCode()).body(Result.fail(e.getCode(), e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Void>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getDefaultMessage() != null ? err.getDefaultMessage() : err.getField() + "不合法")
                .collect(Collectors.joining("; "));
        return ResponseEntity.status(ResultCode.PARAM_ERROR.getCode()).body(Result.fail(ResultCode.PARAM_ERROR.getCode(), message));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Result<Void>> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        return ResponseEntity.status(ResultCode.PARAM_ERROR.getCode()).body(Result.fail(ResultCode.PARAM_ERROR.getCode(), "请求参数格式不正确"));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Result<Void>> handleAuthenticationException(AuthenticationException e) {
        String message = "用户名或密码错误";
        if (e instanceof DisabledException) {
            message = "账号已被禁用";
        } else if (e instanceof LockedException) {
            message = "账号已被锁定";
        }
        return ResponseEntity.status(ResultCode.UNAUTHORIZED.getCode()).body(Result.fail(ResultCode.UNAUTHORIZED.getCode(), message));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Result<Void>> handleAccessDeniedException(AccessDeniedException e) {
        return ResponseEntity.status(ResultCode.FORBIDDEN.getCode()).body(Result.fail(ResultCode.FORBIDDEN.getCode(), "暂无访问权限"));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Result<Void>> handleDataIntegrityException(DataIntegrityViolationException e) {
        log.warn("数据库约束性冲突: {}", e.getMessage());
        return ResponseEntity.status(ResultCode.CONFLICT.getCode()).body(Result.fail(ResultCode.CONFLICT.getCode(), "数据已存在"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(Exception e) {
        log.error("系统未处理错误: {}", e.getMessage());
        return ResponseEntity.status(ResultCode.INTERNAL_ERROR.getCode()).body(Result.fail(ResultCode.INTERNAL_ERROR.getCode(), "系统内部错误"));
    }
}
