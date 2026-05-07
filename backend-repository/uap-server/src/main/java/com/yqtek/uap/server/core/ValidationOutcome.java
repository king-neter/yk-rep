package com.yqtek.uap.server.core;

import org.apereo.cas.authentication.principal.Principal;

import java.util.Objects;

public class ValidationOutcome {
    private final boolean success;
    private final Principal principal;
    private final String service;
    private final String code;
    private final String message;

    /**
     * 创建 ValidationOutcome 对象
     *
     * @param: success
     * @param: principal
     * @param: service
     * @param: code
     * @param: message
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ValidationOutcome(boolean success, Principal principal, String service, String code, String message) {
        this.success = success;
        this.principal = principal;
        this.service = service;
        this.code = code;
        this.message = message;
    }

    /**
     * 构建校验成功结果
     *
     * @param: principal
     * @param: service
     * @return: com.yqtek.uap.server.core.ValidationOutcome
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public static ValidationOutcome success(Principal principal, String service) {
        return new ValidationOutcome(true, principal, service, null, null);
    }

    /**
     * 构建校验失败结果
     *
     * @param: code
     * @param: message
     * @return: com.yqtek.uap.server.core.ValidationOutcome
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public static ValidationOutcome failure(String code, String message) {
        return new ValidationOutcome(false, null, null, code, message);
    }

    /**
     * 判断成功状态
     *
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * 获取主体信息
     *
     * @return: org.apereo.cas.authentication.principal.Principal
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Principal getPrincipal() {
        return principal;
    }

    /**
     * 获取服务地址
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getService() {
        return service;
    }

    /**
     * 获取错误编码
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getCode() {
        return code;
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
        if (!(o instanceof ValidationOutcome that)) {
            return false;
        }
        return success == that.success
                && Objects.equals(principal, that.principal)
                && Objects.equals(service, that.service)
                && Objects.equals(code, that.code)
                && Objects.equals(message, that.message);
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
        return Objects.hash(success, principal, service, code, message);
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
        return "ValidationOutcome[success=" + success
                + ", principal=" + principal
                + ", service=" + service
                + ", code=" + code
                + ", message=" + message + "]";
    }
}
