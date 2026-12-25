package com.mydiary.dto;

import com.mydiary.common.constant.AppConst;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 注册请求参数
 * <p>确认密码不做后端校验：两次输入一致性由前端表单保证，后端只收最终值</p>
 *
 * @author my-diary
 */
@Data
@Schema(description = "注册请求参数")
public class RegisterDTO {

    @Schema(description = "用户名（2 ~ 20 字符）", example = "admin", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入用户名")
    @Size(min = AppConst.Auth.USERNAME_MIN_LENGTH, max = AppConst.Auth.USERNAME_MAX_LENGTH,
            message = "用户名长度为 2 ~ 20 个字符")
    private String username;

    @Schema(description = "密码（至少 6 位）", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入密码")
    @Size(min = AppConst.Auth.PASSWORD_MIN_LENGTH, max = AppConst.Auth.PASSWORD_MAX_LENGTH,
            message = "密码长度为 6 ~ 64 位")
    private String password;
}
