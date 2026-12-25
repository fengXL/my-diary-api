package com.mydiary.common.exception;

import com.mydiary.common.result.ResultCode;
import lombok.Getter;

/**
 * 业务异常，抛出后由全局异常处理器统一包装为 {@link com.mydiary.common.result.Result} 返回
 *
 * @author my-diary
 */
@Getter
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.FAIL.getCode();
    }

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }

    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }
}
