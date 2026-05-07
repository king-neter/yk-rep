package com.yqtek.uap.server.core;

import org.springframework.http.HttpStatus;

public class SsoException extends RuntimeException {

    private final HttpStatus status;

    /**
     * 创建 SsoException 对象
     *
     * @param: status
     * @param: message
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public SsoException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    /**
     * 获取状态
     *
     * @return: org.springframework.http.HttpStatus
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public HttpStatus getStatus() {
        return status;
    }
}
