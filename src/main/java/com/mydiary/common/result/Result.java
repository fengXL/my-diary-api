package com.mydiary.common.result;

import lombok.Data;

/**
 * 统一响应结果封装
 *
 * @param <T> 数据类型
 * @author my-diary
 */
@Data
public class Result<T> {

    /** 响应码，0 表示成功 */
    private int code;

    /** 响应信息 */
    private String message;

    /** 响应数据 */
    private T data;

    /**
     * 成功（无数据）
     */
    public static <T> Result<T> ok() {
        return build(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), null);
    }

    /**
     * 成功（带数据）
     */
    public static <T> Result<T> ok(T data) {
        return build(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }

    /**
     * 失败（使用预定义响应码）
     */
    public static <T> Result<T> fail(ResultCode resultCode) {
        return build(resultCode.getCode(), resultCode.getMessage(), null);
    }

    /**
     * 失败（使用预定义响应码，自定义提示信息）
     */
    public static <T> Result<T> fail(ResultCode resultCode, String message) {
        return build(resultCode.getCode(), message, null);
    }

    /**
     * 失败（自定义响应码与提示信息）
     */
    public static <T> Result<T> fail(int code, String message) {
        return build(code, message, null);
    }

    private static <T> Result<T> build(int code, String message, T data) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }
}
