package com.mydiary.dto;

import com.mydiary.common.constant.AppConst;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 修改密码请求参数
 *
 * @author my-diary
 */
@Data
@Schema(description = "修改密码请求参数")
public class ChangePasswordDTO {

    @Schema(description = "原密码", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入原密码")
    private String oldPassword;

    @Schema(description = "新密码（至少 6 位）", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "请输入新密码")
    @Size(min = AppConst.Auth.PASSWORD_MIN_LENGTH, max = AppConst.Auth.PASSWORD_MAX_LENGTH,
            message = "密码长度为 6 ~ 64 位")
    private String newPassword;
}
