package com.mydiary.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一响应码枚举
 *
 * @author my-diary
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /** 成功 */
    SUCCESS(0, "成功"),

    /** 系统异常 */
    FAIL(500, "系统繁忙，请稍后重试"),

    /** 参数错误 */
    PARAM_ERROR(400, "参数错误"),

    /** 未登录或登录已过期 */
    UNAUTHORIZED(401, "未登录或登录已过期"),

    /** 无权限访问 */
    FORBIDDEN(403, "无权限访问"),

    /** 资源不存在 */
    NOT_FOUND(404, "资源不存在"),

    /** 用户名已存在（登录认证模块） */
    USERNAME_EXISTS(1001, "用户名已存在"),

    /** 用户名或密码错误（登录认证模块，统一提示防账号枚举） */
    LOGIN_FAILED(1002, "用户名或密码错误"),

    /** 原密码不正确（登录认证模块） */
    OLD_PASSWORD_ERROR(1003, "原密码不正确");

    private final int code;

    private final String message;
}
