package com.mydiary.controller;

import com.mydiary.common.constant.AppConst;
import com.mydiary.common.context.UserContext;
import com.mydiary.common.result.Result;
import com.mydiary.dto.ChangePasswordDTO;
import com.mydiary.dto.LoginDTO;
import com.mydiary.dto.RegisterDTO;
import com.mydiary.service.AuthService;
import com.mydiary.vo.LoginVO;
import com.mydiary.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录认证接口：注册 / 登录 / 当前用户 / 登出 / 修改密码
 *
 * @author my-diary
 */
@Tag(name = "登录认证")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "注册")
    @PostMapping(AppConst.Auth.REGISTER)
    public Result<UserVO> register(@Valid @RequestBody RegisterDTO dto) {
        return Result.ok(authService.register(dto));
    }

    @Operation(summary = "登录")
    @PostMapping(AppConst.Auth.LOGIN)
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        return Result.ok(authService.login(dto));
    }

    @Operation(summary = "当前用户信息")
    @GetMapping(AppConst.Auth.ME)
    public Result<UserVO> me() {
        return Result.ok(authService.getCurrentUser(UserContext.getRequiredUserId()));
    }

    @Operation(summary = "登出（JWT 无状态，前端清除本地 token 即可）")
    @PostMapping(AppConst.Auth.LOGOUT)
    public Result<Void> logout() {
        return Result.ok();
    }

    @Operation(summary = "修改密码")
    @PutMapping(AppConst.Auth.PASSWORD)
    public Result<Void> changePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        authService.changePassword(UserContext.getRequiredUserId(), dto);
        return Result.ok();
    }
}
