package com.shorts.image_generator_backend.global.error;

public class BusinessException extends RuntimeException {
    private final ErrorCode errorCode;
    public BusinessException(ErrorCode code) { super(code.getMessage()); this.errorCode = code; }
    public ErrorCode getErrorCode() { return errorCode; }
}
