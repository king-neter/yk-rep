package com.yqtek.common.api;

import com.yqtek.common.enums.ApiResponseStatus;
import com.yqtek.common.enums.CommonResponseCode;

import java.time.Instant;
import java.util.Objects;

public final class ApiResponses {

    private ApiResponses() {
        throw new UnsupportedOperationException("ApiResponses cannot be instantiated");
    }

    public static ApiResponse<Void> success() {
        return success(null);
    }

    public static <T> ApiResponse<T> success(T data) {
        return success(CommonResponseCode.SUCCESS, data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return of(ApiResponseStatus.SUCCESS, CommonResponseCode.SUCCESS.getCode(), message, data);
    }

    public static <T> ApiResponse<T> success(ResponseCode responseCode, T data) {
        ResponseCode code = requireResponseCode(responseCode);
        return of(ApiResponseStatus.SUCCESS, code.getCode(), code.getMessage(), data);
    }

    public static ApiResponse<Void> fail(ResponseCode responseCode) {
        ResponseCode code = requireResponseCode(responseCode);
        return fail(code.getCode(), code.getMessage());
    }

    public static ApiResponse<Void> fail(ResponseCode responseCode, String message) {
        ResponseCode code = requireResponseCode(responseCode);
        return fail(code.getCode(), message);
    }

    public static ApiResponse<Void> fail(String code, String message) {
        return of(ApiResponseStatus.FAIL, code, message, null);
    }

    public static <T> ApiResponse<T> of(boolean success, T data, ResponseCode failureCode) {
        if (success) {
            return success(data);
        }
        ResponseCode code = requireResponseCode(failureCode);
        return of(ApiResponseStatus.FAIL, code.getCode(), code.getMessage(), data);
    }

    public static <T> ApiResponse<T> of(ApiResponseStatus status, String code, String message, T data) {
        Objects.requireNonNull(status, "status must not be null");
        return new ApiResponse<>(status.getValue(), code, message, data, Instant.now());
    }

    private static ResponseCode requireResponseCode(ResponseCode responseCode) {
        return Objects.requireNonNull(responseCode, "responseCode must not be null");
    }
}
