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
}
