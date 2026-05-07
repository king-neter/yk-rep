package com.yqtek.uap.server.dto;

import java.time.Instant;
import java.util.Objects;

public class LoginResponse {
    private String status;
    private PrincipalResponse principal;
    private Instant expiresAt;
    private String serviceTicket;
    private String redirectUrl;

    /**
     * 创建 LoginResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginResponse() {
    }

    /**
     * 创建 LoginResponse 对象
     *
     * @param: status
     * @param: principal
     * @param: expiresAt
     * @param: serviceTicket
     * @param: redirectUrl
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginResponse(String status,
                         PrincipalResponse principal,
                         Instant expiresAt,
                         String serviceTicket,
                         String redirectUrl) {
        this.status = status;
        this.principal = principal;
        this.expiresAt = expiresAt;
        this.serviceTicket = serviceTicket;
        this.redirectUrl = redirectUrl;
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
     * 获取主体信息
     *
     * @return: com.yqtek.uap.server.dto.PrincipalResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public PrincipalResponse getPrincipal() {
        return principal;
    }

    /**
     * 设置主体信息
     *
     * @param: principal
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setPrincipal(PrincipalResponse principal) {
        this.principal = principal;
    }

    /**
     * 获取过期时间
     *
     * @return: java.time.Instant
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Instant getExpiresAt() {
        return expiresAt;
    }

    /**
     * 设置过期时间
     *
     * @param: expiresAt
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    /**
     * 获取服务票据
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getServiceTicket() {
        return serviceTicket;
    }

    /**
     * 设置服务票据
     *
     * @param: serviceTicket
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setServiceTicket(String serviceTicket) {
        this.serviceTicket = serviceTicket;
    }

    /**
     * 获取重定向地址
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getRedirectUrl() {
        return redirectUrl;
    }

    /**
     * 设置重定向地址
     *
     * @param: redirectUrl
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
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
        if (!(o instanceof LoginResponse that)) {
            return false;
        }
        return Objects.equals(status, that.status)
                && Objects.equals(principal, that.principal)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(serviceTicket, that.serviceTicket)
                && Objects.equals(redirectUrl, that.redirectUrl);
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
        return Objects.hash(status, principal, expiresAt, serviceTicket, redirectUrl);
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
        return "LoginResponse[status=" + status
                + ", principal=" + principal
                + ", expiresAt=" + expiresAt
                + ", serviceTicket=" + serviceTicket
                + ", redirectUrl=" + redirectUrl + "]";
    }
}
