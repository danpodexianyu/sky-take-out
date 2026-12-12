package com.sky.common.result;

import lombok.Getter;

/**
 * 统一响应包装类
 *
 * @param <T> 返回数据类型
 * @author ryan fawcett
 * @since 0.0.1
 */
@Getter
public class CommonResult<T> {

    private Integer code;
    private String message;
    private T data;

    @SuppressWarnings("unused")
    private CommonResult() {
    }

    private CommonResult(Integer code, String message, T data) {
        // 业务码不能为空
        if (code == null) {
            throw new IllegalArgumentException("Result code cannot be null");
        }
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 默认成功返回, 无返回数据
     *
     * @return 通用响应实体
     */
    public static <T> CommonResult<T> ok() {
        return new CommonResult<>(CommonResultCode.SUCCESS.getCode(), CommonResultCode.SUCCESS.getMessage(), null);
    }

    /**
     * 返回成功响应, 携带返回数据
     *
     * @param data 响应数据
     * @param <T>  返回数据类型
     * @return 通用响应实体
     */
    public static <T> CommonResult<T> ok(T data) {
        return new CommonResult<>(CommonResultCode.SUCCESS.getCode(), CommonResultCode.SUCCESS.getMessage(), data);
    }

    /**
     * 返回服务器响应异常, 自定义提示信息
     *
     * @param message 错误描述
     * @return 通用响应实体
     */
    public static <T> CommonResult<T> error(String message) {
        return new CommonResult<>(CommonResultCode.SERVER_ERROR.getCode(), message, null);
    }

    /**
     * 返回错误响应, 自定义业务码和提示信息
     *
     * @param code    业务错误码
     * @param message 错误描述
     */
    public static <T> CommonResult<T> error(Integer code, String message) {
        return new CommonResult<>(code, message, null);
    }
}
