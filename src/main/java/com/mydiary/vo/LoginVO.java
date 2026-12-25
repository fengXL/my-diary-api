package com.mydiary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录成功响应：token + 用户信息
 *
 * @author my-diary
 */
@Data
@Schema(description = "登录成功响应")
public class LoginVO {

    @Schema(description = "JWT token，后续请求放在 Authorization: Bearer <token> 头中")
    private String token;

    @Schema(description = "用户信息")
    private UserVO user;
}
