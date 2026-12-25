package com.mydiary.service.impl;

import com.mydiary.common.exception.BusinessException;
import com.mydiary.common.result.ResultCode;
import com.mydiary.dto.ChangePasswordDTO;
import com.mydiary.dto.LoginDTO;
import com.mydiary.dto.RegisterDTO;
import com.mydiary.entity.User;
import com.mydiary.mapper.UserMapper;
import com.mydiary.service.AuthService;
import com.mydiary.util.JwtUtil;
import com.mydiary.vo.LoginVO;
import com.mydiary.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 登录认证服务实现
 *
 * @author my-diary
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserVO register(RegisterDTO dto) {
        if (userMapper.findByUsername(dto.getUsername()) != null) {
            throw new BusinessException(ResultCode.USERNAME_EXISTS);
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setNickname(dto.getUsername());
        userMapper.insert(user);

        log.info("用户注册成功, userId={}, username={}", user.getId(), user.getUsername());
        return UserVO.from(user);
    }

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = userMapper.findByUsername(dto.getUsername());
        // 用户不存在与密码错误统一提示，不泄露账号是否存在
        if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_FAILED);
        }

        LoginVO vo = new LoginVO();
        vo.setToken(jwtUtil.generateToken(user.getId(), user.getUsername()));
        vo.setUser(UserVO.from(user));
        log.info("用户登录成功, userId={}", user.getId());
        return vo;
    }

    @Override
    public UserVO getCurrentUser(Long userId) {
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return UserVO.from(user);
    }

    @Override
    public void changePassword(Long userId, ChangePasswordDTO dto) {
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.OLD_PASSWORD_ERROR);
        }

        userMapper.updatePassword(userId, passwordEncoder.encode(dto.getNewPassword()));
        log.info("用户修改密码成功, userId={}", userId);
    }
}
