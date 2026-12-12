package com.sky.common.exception;

import com.sky.common.result.CommonResultCode;
import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {

    private final Integer code;
    private final String message;

    public BaseException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BaseException(CommonResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }
}
