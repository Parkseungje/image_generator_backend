package com.shorts.image_generator_backend.global.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    NOT_FOUND(404, "G001", "리소스를 찾을 수 없습니다."),
    BAD_REQUEST(400, "G002", "잘못된 요청입니다.");
    private final int status;
    private final String code;
    private final String message;
}
