package com.shorts.image_generator_backend.global.error;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusiness(BusinessException e) {
        var body = Map.of("code", e.getErrorCode().getCode(), "message", e.getMessage());
        return ResponseEntity.status(e.getErrorCode().getStatus()).body(body);
    }
}
