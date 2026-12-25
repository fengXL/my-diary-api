package com.mydiary.util;

import com.mydiary.common.constant.AppConst;
import com.mydiary.config.AppProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT 工具：token 签发与解析
 * <p>解析失败（过期 / 签名不合法 / 格式错误）统一抛出
 * {@link com.mydiary.common.exception.BusinessException}（code=401），
 * 由全局异常处理器统一包装返回</p>
 *
 * @author my-diary
 */
@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final AppProperties appProperties;

    /**
     * 签发 token
     *
     * @param userId   用户ID
     * @param username 用户名
     * @return JWT 字符串
     */
    public String generateToken(Long userId, String username) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + expireMillis());
        return Jwts.builder()
                .claim(AppConst.Auth.CLAIM_USER_ID, userId)
                .claim(AppConst.Auth.CLAIM_USERNAME, username)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(secretKey())
                .compact();
    }

    /**
     * 解析并校验 token
     *
     * @param token JWT 字符串
     * @return claims
     * @throws ExpiredJwtException token 已过期
     * @throws JwtException        签名不合法或格式错误
     */
    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * 获取签名密钥（HS256 要求至少 32 字节）
     */
    private SecretKey secretKey() {
        return Keys.hmacShaKeyFor(
                appProperties.getAuth().getJwtSecret().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * token 有效期（毫秒）
     */
    private long expireMillis() {
        return appProperties.getAuth().getTokenExpireHours() * 3600_000L;
    }
}
