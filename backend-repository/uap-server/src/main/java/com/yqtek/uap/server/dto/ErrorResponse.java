package com.yqtek.uap.server.dto;

import java.time.Instant;
import java.util.Objects;

public class ErrorResponse {
    private String status;
    private String error;
    private String message;
    private Instant timestamp;

    /**
     * 创建 ErrorResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ErrorResponse() {
    }

    /**
     * 创建 ErrorResponse 对象
     *
     * @param: status
     * @param: error
     * @param: message
     * @param: timestamp
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ErrorResponse(String status, String error, String message, Instant timestamp) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = timestamp;
    }

    /**
     * 构建失败响应
     *
     * @param: error
     * @param: message
     * @return: com.yqtek.uap.server.dto.ErrorResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public static ErrorResponse fail(String error, String message) {
        return new ErrorResponse("fail", error, message, Instant.now());
    }

    /**
     * 获取状态
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置状态
     *
     * @param: status
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 获取错误编码
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getError() {
        return error;
    }

    /**
     * 设置错误编码
     *
     * @param: error
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * 获取消息
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置消息
     *
     * @param: message
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * 获取时间戳
     *
     * @return: java.time.Instant
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Instant getTimestamp() {
        return timestamp;
    }

    /**
     * 设置时间戳
     *
     * @param: timestamp
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * 比较对象是否相等
     *
     * @param: o
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ErrorResponse that)) {
            return false;
        }
        return Objects.equals(status, that.status)
                && Objects.equals(error, that.error)
                && Objects.equals(message, that.message)
                && Objects.equals(timestamp, that.timestamp);
    }

    /**
     * 生成哈希值
     *
     * @return: int
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public int hashCode() {
        return Objects.hash(status, error, message, timestamp);
    }

    /**
     * 转换为字符串
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public String toString() {
        return "ErrorResponse[status=" + status
                + ", error=" + error
                + ", message=" + message
                + ", timestamp=" + timestamp + "]";
    }
}
