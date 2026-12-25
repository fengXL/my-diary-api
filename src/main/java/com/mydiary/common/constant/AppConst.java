package com.mydiary.common.constant;

/**
 * 项目全局常量类，按业务使用静态内部类分组
 * <p>参考 mall 项目 AppConst 结构</p>
 *
 * @author my-diary
 */
public final class AppConst {

    private AppConst() {
    }

    /**
     * Web 接口相关常量
     */
    public static final class Web {

        /** 接口统一前缀 */
        public static final String API_PREFIX = "/api";

        /** 健康检查接口 */
        public static final String HEALTH = API_PREFIX + "/health";

        /** Swagger UI 文档路径前缀 */
        public static final String SWAGGER_UI = "/swagger-ui";

        /** OpenAPI JSON 文档路径前缀 */
        public static final String API_DOCS = "/v3/api-docs";

        /** 跨域预检请求缓存时间（秒） */
        public static final long CORS_MAX_AGE_SECONDS = 3600L;

        private Web() {
        }
    }

    /**
     * 通用常量
     */
    public static final class Common {

        /** 项目顶层包名 */
        public static final String BASE_PACKAGE = "com.mydiary";

        /** Mapper 层包名 */
        public static final String MAPPER_PACKAGE = BASE_PACKAGE + ".mapper";

        private Common() {
        }
    }

    /**
     * 登录认证模块常量
     */
    public static final class Auth {

        /** 认证接口统一前缀 */
        public static final String API_PREFIX = Web.API_PREFIX + "/auth";

        /** 注册接口 */
        public static final String REGISTER = API_PREFIX + "/register";

        /** 登录接口 */
        public static final String LOGIN = API_PREFIX + "/login";

        /** 当前用户信息接口 */
        public static final String ME = API_PREFIX + "/me";

        /** 登出接口 */
        public static final String LOGOUT = API_PREFIX + "/logout";

        /** 修改密码接口 */
        public static final String PASSWORD = API_PREFIX + "/password";

        /** Authorization 请求头名称 */
        public static final String TOKEN_HEADER = "Authorization";

        /** Bearer token 前缀（含空格） */
        public static final String TOKEN_PREFIX = "Bearer ";

        /** JWT claims：用户ID */
        public static final String CLAIM_USER_ID = "userId";

        /** JWT claims：用户名 */
        public static final String CLAIM_USERNAME = "username";

        /** 用户名最小长度 */
        public static final int USERNAME_MIN_LENGTH = 2;

        /** 用户名最大长度 */
        public static final int USERNAME_MAX_LENGTH = 20;

        /** 密码最小长度 */
        public static final int PASSWORD_MIN_LENGTH = 6;

        /** 密码最大长度 */
        public static final int PASSWORD_MAX_LENGTH = 64;

        private Auth() {
        }
    }
}
