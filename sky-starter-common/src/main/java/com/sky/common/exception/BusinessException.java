package com.sky.common.exception;

import com.sky.common.result.CommonResultCode;

public class BusinessException extends BaseException {

    public BusinessException(CommonResultCode resultCode) {
        super(resultCode);
    }

    public BusinessException(Integer code, String message) {
        super(code, message);
    }

    public BusinessException(String message) {
        super(CommonResultCode.SERVER_ERROR.getCode(), message);
    }
}
