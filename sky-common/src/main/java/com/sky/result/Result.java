package com.sky.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 后端接口统一返回实体
 * <p>
 * 全局API响应包装对象, 所有控制器接口统一以此对象作为返回值
 *
 * @param <T> 业务数据的泛型类型
 * @author ryan fawcett
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public class Result<T> {

    /**
     * 状态码, 参考 {@link ResultCode}
     */
    private Integer code;

    /**
     * 提示信息, 用于前端展示或日志查看
     */
    private String message;

    /**
     * 返回数据
     */
    private T data;

    /**
     * 私有构造器, 禁止外部直接通过 new 关键字创建实例, 统一使用静态方法构建
     */
    @SuppressWarnings("unused")
    private Result() {
    }

    /**
     * 全参数构建返回对象
     *
     * @param code    业务状态码
     * @param message 提示消息
     * @param data    返回数据
     * @param <T>     数据泛型
     * @return Result实例
     */
    public static <T> Result<T> build(Integer code, String message, T data) {
        return new Result<>(code, message, data);
    }

    /**
     * 根据状态码枚举 + 返回数据构建响应
     *
     * @param resultCode 业务状态枚举
     * @param data       返回数据
     * @param <T>        数据泛型
     * @return Result实例
     */
    public static <T> Result<T> build(ResultCode resultCode, T data) {
        return build(resultCode.getCode(), resultCode.getMessage(), data);
    }

    /**
     * 根据状态码枚举构建响应，不携带data
     *
     * @param resultCode 业务状态枚举
     * @param <T>        数据泛型
     * @return Result实例
     */
    public static <T> Result<T> build(ResultCode resultCode) {
        return build(resultCode, null);
    }

    /**
     * 请求成功，无返回数据，使用默认成功提示
     *
     * @param <T> 数据泛型
     * @return Result实例
     */
    public static <T> Result<T> ok() {
        return build(ResultCode.SUCCESS);
    }

    /**
     * 请求成功，自定义提示信息并携带返回数据
     *
     * @param message 自定义成功提示
     * @param data    返回数据
     * @param <T>     数据泛型
     * @return Result实例
     */
    public static <T> Result<T> ok(String message, T data) {
        return build(ResultCode.SUCCESS.getCode(), message, data);
    }

    /**
     * 请求成功，携带返回数据，使用默认成功提示
     *
     * @param data 返回数据
     * @param <T>  数据泛型
     * @return Result实例
     */
    public static <T> Result<T> ok(T data) {
        return build(ResultCode.SUCCESS, data);
    }

    /**
     * 默认系统异常，使用50000状态码与默认提示，无data
     *
     * @param <T> 数据泛型
     * @return Result实例
     */
    public static <T> Result<T> error() {
        return build(ResultCode.SYSTEM_ERROR);
    }

    /**
     * 自定义业务错误码和错误信息，不携带data
     *
     * @param code    自定义业务状态码
     * @param message 错误提示信息
     * @param <T>     数据泛型
     * @return Result实例
     */
    public static <T> Result<T> error(Integer code, String message) {
        return build(code, message, null);
    }

    /**
     * 根据状态枚举返回错误信息，不携带data
     *
     * @param resultCode 业务状态枚举
     * @param <T>        数据泛型
     * @return Result实例
     */
    public static <T> Result<T> error(ResultCode resultCode) {
        return build(resultCode.getCode(), resultCode.getMessage(), null);
    }

}
