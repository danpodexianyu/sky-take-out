package com.sky.common.result;

import lombok.Getter;

/**
 * 统一业务响应状态枚举
 *
 * @author ryan fawcett
 * @since 0.0.1
 */
@Getter
public enum CommonResultCode {

    SUCCESS(0, "操作成功"),
    SERVER_ERROR(50000, "系统异常, 请稍后重试");

    private final int code;
    private final String message;

    CommonResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
