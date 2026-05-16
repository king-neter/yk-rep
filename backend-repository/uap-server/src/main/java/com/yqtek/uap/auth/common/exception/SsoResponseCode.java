package com.yqtek.uap.auth.common.exception;

import com.yqtek.common.api.ResponseCode;

public enum SsoResponseCode implements ResponseCode {

    CREDENTIALS_REQUIRED("SSO_CREDENTIALS_REQUIRED", "Username or password is empty"),
    INVALID_CREDENTIALS("SSO_INVALID_CREDENTIALS", "Invalid username or password"),
    SESSION_REQUIRED("SSO_SESSION_REQUIRED", "No active SSO session"),
    SERVICE_REQUIRED("SSO_SERVICE_REQUIRED", "Service is required"),
    SERVICE_NOT_REGISTERED("SSO_SERVICE_NOT_REGISTERED", "Service is not registered"),
    INVALID_SERVICE_PATTERN("SSO_INVALID_SERVICE_PATTERN", "Invalid service registry pattern");

    private final String code;
    private final String message;

    SsoResponseCode(String code, String message) {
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
