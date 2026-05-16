package com.yqtek.uap.auth.common.exception;

import com.yqtek.common.api.ResponseCode;
import com.yqtek.common.enums.CommonResponseCode;
import com.yqtek.common.exception.ApiException;
import org.springframework.http.HttpStatus;

public class SsoException extends ApiException {

    public SsoException(HttpStatus status, String message) {
        super(responseCode(status), message, status);
    }

    public SsoException(HttpStatus status, ResponseCode responseCode) {
        super(responseCode, responseCode.getMessage(), status);
    }

    public SsoException(HttpStatus status, ResponseCode responseCode, String message) {
        super(responseCode, message, status);
    }

    private static ResponseCode responseCode(HttpStatus status) {
        return switch (status) {
            case BAD_REQUEST -> CommonResponseCode.BAD_REQUEST;
            case UNAUTHORIZED -> CommonResponseCode.UNAUTHORIZED;
            case FORBIDDEN -> CommonResponseCode.FORBIDDEN;
            case NOT_FOUND -> CommonResponseCode.NOT_FOUND;
            default -> CommonResponseCode.INTERNAL_SERVER_ERROR;
        };
    }
}
