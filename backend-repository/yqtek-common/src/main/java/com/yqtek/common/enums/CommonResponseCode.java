package com.yqtek.common.enums;

import com.yqtek.common.api.ResponseCode;
import com.yqtek.common.constant.ApiConstants;

public enum CommonResponseCode implements ResponseCode {

    SUCCESS(ApiConstants.CODE_SUCCESS, ApiConstants.MESSAGE_SUCCESS),
    BAD_REQUEST(ApiConstants.CODE_BAD_REQUEST, ApiConstants.MESSAGE_BAD_REQUEST),
    UNAUTHORIZED(ApiConstants.CODE_UNAUTHORIZED, ApiConstants.MESSAGE_UNAUTHORIZED),
    FORBIDDEN(ApiConstants.CODE_FORBIDDEN, ApiConstants.MESSAGE_FORBIDDEN),
    NOT_FOUND(ApiConstants.CODE_NOT_FOUND, ApiConstants.MESSAGE_NOT_FOUND),
    VALIDATION_ERROR(ApiConstants.CODE_VALIDATION_ERROR, ApiConstants.MESSAGE_VALIDATION_ERROR),
    INTERNAL_SERVER_ERROR(ApiConstants.CODE_INTERNAL_SERVER_ERROR, ApiConstants.MESSAGE_INTERNAL_SERVER_ERROR);

    private final String code;
    private final String message;

    CommonResponseCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
