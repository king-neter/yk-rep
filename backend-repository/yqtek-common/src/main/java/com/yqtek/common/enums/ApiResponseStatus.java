package com.yqtek.common.enums;

import com.yqtek.common.constant.ApiConstants;

public enum ApiResponseStatus {

    SUCCESS(ApiConstants.STATUS_SUCCESS),
    FAIL(ApiConstants.STATUS_FAIL);

    private final String value;

    ApiResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static ApiResponseStatus fromSuccess(boolean success) {
        return success ? SUCCESS : FAIL;
    }
}
