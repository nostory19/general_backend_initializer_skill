package com.demo.common.util;

import com.demo.common.error.ErrorCode;
import com.demo.common.response.BaseResponse;

public final class ResultUtils {

    private ResultUtils() {
    }

    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), data);
    }

    public static BaseResponse<Boolean> success() {
        return success(true);
    }

    public static BaseResponse<Object> error(int code, String message) {
        return new BaseResponse<>(code, message, null);
    }

    public static BaseResponse<Object> error(ErrorCode errorCode) {
        return new BaseResponse<>(errorCode.getCode(), errorCode.getMessage(), null);
    }
}
