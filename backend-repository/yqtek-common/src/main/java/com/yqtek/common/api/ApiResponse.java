package com.yqtek.common.api;

import com.yqtek.common.constant.ApiConstants;

import java.time.Instant;
import java.util.Objects;

public class ApiResponse<T> {

    private String status;
    private String code;
    private String message;
    private T data;
    private Instant timestamp;

    public ApiResponse() {
    }

    public ApiResponse(String status, String code, String message, T data, Instant timestamp) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestamp = timestamp;
    }

    public boolean isSuccess() {
        return ApiConstants.STATUS_SUCCESS.equals(status);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ApiResponse<?> that)) {
            return false;
        }
        return Objects.equals(status, that.status)
                && Objects.equals(code, that.code)
                && Objects.equals(message, that.message)
                && Objects.equals(data, that.data)
                && Objects.equals(timestamp, that.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, code, message, data, timestamp);
    }

    @Override
    public String toString() {
        return "ApiResponse[status=" + status
                + ", code=" + code
                + ", message=" + message
                + ", data=" + data
                + ", timestamp=" + timestamp + "]";
    }
}
