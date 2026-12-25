package com.mydiary.common.context;

import com.mydiary.common.exception.BusinessException;
import com.mydiary.common.result.ResultCode;

/**
 * 当前登录用户上下文：LoginInterceptor 校验通过后写入，业务代码随处读取
 * <p>基于 ThreadLocal，与请求线程绑定；拦截器 afterCompletion 中必须清理，防止线程复用串数据</p>
 *
 * @author my-diary
 */
public final class UserContext {

    private static final ThreadLocal<Long> USER_ID = ThreadLocal.withInitial(() -> null);

    private UserContext() {
    }

    /**
     * 写入当前用户ID（拦截器调用）
     */
    public static void setUserId(Long userId) {
        USER_ID.set(userId);
    }

    /**
     * 读取当前用户ID；未登录场景（如公开接口）返回 null
     */
    public static Long getUserId() {
        return USER_ID.get();
    }

    /**
     * 读取当前用户ID，未登录时直接抛 401 业务异常
     * <p>业务方法确信需要登录态时用这个，避免到处判空</p>
     */
    public static Long getRequiredUserId() {
        Long userId = USER_ID.get();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return userId;
    }

    /**
     * 清理 ThreadLocal（拦截器 afterCompletion 调用）
     */
    public static void clear() {
        USER_ID.remove();
    }
}
