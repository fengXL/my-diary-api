package com.mydiary.common.result;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Result 统一响应封装单元测试（不依赖数据库与 Spring 上下文）
 *
 * @author my-diary
 */
class ResultTest {

    @Test
    void okShouldReturnSuccessCodeAndData() {
        Result<String> result = Result.ok("hello");
        assertEquals(ResultCode.SUCCESS.getCode(), result.getCode());
        assertEquals(ResultCode.SUCCESS.getMessage(), result.getMessage());
        assertEquals("hello", result.getData());
    }

    @Test
    void okWithoutDataShouldReturnNullData() {
        Result<Void> result = Result.ok();
        assertEquals(ResultCode.SUCCESS.getCode(), result.getCode());
        assertNull(result.getData());
    }

    @Test
    void failShouldUseGivenCodeAndMessage() {
        Result<Void> result = Result.fail(ResultCode.PARAM_ERROR, "名称不能为空");
        assertEquals(ResultCode.PARAM_ERROR.getCode(), result.getCode());
        assertEquals("名称不能为空", result.getMessage());
        assertNull(result.getData());
    }
}
