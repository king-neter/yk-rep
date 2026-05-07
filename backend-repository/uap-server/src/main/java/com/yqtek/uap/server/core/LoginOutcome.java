package com.yqtek.uap.server.core;

import org.apereo.cas.authentication.principal.Principal;

import java.time.Instant;
import java.util.Objects;

public class LoginOutcome {
    private final Principal principal;
    private final Instant ticketGrantingTicketExpiresAt;
    private final String serviceTicket;
    private final String redirectUrl;

    /**
     * 创建 LoginOutcome 对象
     *
     * @param: principal
     * @param: ticketGrantingTicketExpiresAt
     * @param: serviceTicket
     * @param: redirectUrl
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginOutcome(Principal principal,
                        Instant ticketGrantingTicketExpiresAt,
                        String serviceTicket,
                        String redirectUrl) {
        this.principal = principal;
        this.ticketGrantingTicketExpiresAt = ticketGrantingTicketExpiresAt;
        this.serviceTicket = serviceTicket;
        this.redirectUrl = redirectUrl;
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
     * 获取票据授权会话过期时间
     *
     * @return: java.time.Instant
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Instant getTicketGrantingTicketExpiresAt() {
        return ticketGrantingTicketExpiresAt;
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
        if (!(o instanceof LoginOutcome that)) {
            return false;
        }
        return Objects.equals(principal, that.principal)
                && Objects.equals(ticketGrantingTicketExpiresAt, that.ticketGrantingTicketExpiresAt)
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
        return Objects.hash(principal, ticketGrantingTicketExpiresAt, serviceTicket, redirectUrl);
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
        return "LoginOutcome[principal=" + principal
                + ", ticketGrantingTicketExpiresAt=" + ticketGrantingTicketExpiresAt
                + ", serviceTicket=" + serviceTicket
                + ", redirectUrl=" + redirectUrl + "]";
    }
}
