package com.mydiary.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * 应用自定义配置项，对应 application.yml 中 app 前缀的配置
 *
 * @author my-diary
 */
@Data
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    /** 跨域配置 */
    private final Cors cors = new Cors();

    /** 登录认证配置 */
    private final Auth auth = new Auth();

    @Data
    public static class Cors {

        /** 允许跨域的来源列表 */
        private List<String> allowedOrigins = new ArrayList<>();
    }

    @Data
    public static class Auth {

        /** JWT 签名密钥（生产环境必须通过环境变量 JWT_SECRET 覆盖） */
        private String jwtSecret;

        /** token 有效期（小时） */
        private int tokenExpireHours = 168;
    }
}
