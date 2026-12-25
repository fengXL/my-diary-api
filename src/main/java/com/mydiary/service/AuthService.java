package com.mydiary.service;

import com.mydiary.dto.ChangePasswordDTO;
import com.mydiary.dto.LoginDTO;
import com.mydiary.dto.RegisterDTO;
import com.mydiary.vo.LoginVO;
import com.mydiary.vo.UserVO;

/**
 * 登录认证服务
 *
 * @author my-diary
 */
public interface AuthService {

    /**
     * 注册：用户名查重 → BCrypt 加密 → 入库（昵称默认同用户名）
     *
     * @param dto 注册参数
     * @return 注册成功的用户信息
     */
    UserVO register(RegisterDTO dto);

    /**
     * 登录：校验密码 → 签发 JWT
     * <p>用户不存在与密码错误统一抛 {@link com.mydiary.common.result.ResultCode#LOGIN_FAILED}，防账号枚举</p>
     *
     * @param dto 登录参数
     * @return token 与用户信息
     */
    LoginVO login(LoginDTO dto);

    /**
     * 查询当前登录用户信息（从库取最新资料，昵称可能已被修改）
     *
     * @param userId 当前登录用户ID
     * @return 用户信息
     */
    UserVO getCurrentUser(Long userId);

    /**
     * 修改密码：校验原密码 → BCrypt 加密新密码 → 更新
     * <p>JWT 无状态，改密后旧 token 仍有效，前端需主动登出重新登录</p>
     *
     * @param userId 当前登录用户ID
     * @param dto    改密参数
     */
    void changePassword(Long userId, ChangePasswordDTO dto);
}
