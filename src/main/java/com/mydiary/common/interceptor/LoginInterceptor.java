package com.mydiary.common.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mydiary.common.constant.AppConst;
import com.mydiary.common.context.UserContext;
import com.mydiary.common.result.Result;
import com.mydiary.common.result.ResultCode;
import com.mydiary.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;

/**
 * 登录校验拦截器：校验 Authorization 头中的 JWT，通过后把用户ID写入 {@link UserContext}
 * <p>拦截器阶段无法走 @RestControllerAdvice，因此校验失败时直接手写统一 JSON 响应（code=401）</p>
 *
 * @author my-diary
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LoginInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    private final ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String token = extractToken(request);
        if (token == null) {
            writeUnauthorized(response);
            return false;
        }

        try {
            Claims claims = jwtUtil.parseToken(token);
            Number userId = claims.get(AppConst.Auth.CLAIM_USER_ID, Number.class);
            if (userId == null) {
                writeUnauthorized(response);
                return false;
            }
            UserContext.setUserId(userId.longValue());
            return true;
        } catch (JwtException e) {
            // ExpiredJwtException 是 JwtException 子类，过期/非法/格式错误统一在此拦截
            log.info("token 校验失败({}): {}", e.getClass().getSimpleName(), request.getRequestURI());
            writeUnauthorized(response);
            return false;
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) {
        // 线程复用前必须清理，防止串数据
        UserContext.clear();
    }

    /**
     * 从请求头提取 Bearer token，格式不合法返回 null
     */
    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader(AppConst.Auth.TOKEN_HEADER);
        if (header == null || !header.startsWith(AppConst.Auth.TOKEN_PREFIX)) {
            return null;
        }
        String token = header.substring(AppConst.Auth.TOKEN_PREFIX.length()).trim();
        return token.isEmpty() ? null : token;
    }

    /**
     * 手写统一 401 响应（与 Result 结构一致）
     */
    private void writeUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.getWriter().write(objectMapper.writeValueAsString(Result.fail(ResultCode.UNAUTHORIZED)));
    }
}
