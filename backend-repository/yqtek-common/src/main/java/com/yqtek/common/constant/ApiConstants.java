package com.yqtek.common.constant;

public final class ApiConstants {

    public static final String STATUS_SUCCESS = "success";
    public static final String STATUS_FAIL = "fail";

    public static final String CODE_SUCCESS = "SUCCESS";
    public static final String CODE_BAD_REQUEST = "BAD_REQUEST";
    public static final String CODE_UNAUTHORIZED = "UNAUTHORIZED";
    public static final String CODE_FORBIDDEN = "FORBIDDEN";
    public static final String CODE_NOT_FOUND = "NOT_FOUND";
    public static final String CODE_VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String CODE_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";

    public static final String MESSAGE_SUCCESS = "success";
    public static final String MESSAGE_BAD_REQUEST = "Bad Request";
    public static final String MESSAGE_UNAUTHORIZED = "Unauthorized";
    public static final String MESSAGE_FORBIDDEN = "Forbidden";
    public static final String MESSAGE_NOT_FOUND = "Not Found";
    public static final String MESSAGE_VALIDATION_ERROR = "Validation failed";
    public static final String MESSAGE_INTERNAL_SERVER_ERROR = "Internal Server Error";

    private ApiConstants() {
        throw new UnsupportedOperationException("ApiConstants cannot be instantiated");
    }
}
