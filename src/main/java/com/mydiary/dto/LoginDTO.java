package com.mydiary.dto;

import com.mydiary.common.constant.AppConst;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 登录请求参数
 *
 * @author my-diary
 */
@Data
@Schema(description = "登录请求参数")
public class LoginDTO {

    @Schema(description = "用户名", example = "admin", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入用户名")
    @Size(min = AppConst.Auth.USERNAME_MIN_LENGTH, max = AppConst.Auth.USERNAME_MAX_LENGTH,
            message = "用户名长度为 2 ~ 20 个字符")
    private String username;

    @Schema(description = "密码", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入密码")
    @Size(min = AppConst.Auth.PASSWORD_MIN_LENGTH, max = AppConst.Auth.PASSWORD_MAX_LENGTH,
            message = "密码长度为 6 ~ 64 位")
    private String password;
}
