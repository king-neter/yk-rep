package com.yqtek.uap.server.core;

import org.apereo.cas.authentication.principal.Principal;

import java.time.Instant;
import java.util.Objects;

public class TicketGrantingSession {
    private final String id;
    private final Principal principal;
    private final Instant issuedAt;
    private final Instant expiresAt;

    /**
     * 创建 TicketGrantingSession 对象
     *
     * @param: id
     * @param: principal
     * @param: issuedAt
     * @param: expiresAt
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public TicketGrantingSession(String id, Principal principal, Instant issuedAt, Instant expiresAt) {
        this.id = id;
        this.principal = principal;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
    }

    /**
     * 获取标识
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getId() {
        return id;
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
     * 获取签发时间
     *
     * @return: java.time.Instant
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Instant getIssuedAt() {
        return issuedAt;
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
     * 判断票据是否已过期
     *
     * @param: now
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public boolean isExpired(Instant now) {
        return !expiresAt.isAfter(now);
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
        if (!(o instanceof TicketGrantingSession that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(principal, that.principal)
                && Objects.equals(issuedAt, that.issuedAt)
                && Objects.equals(expiresAt, that.expiresAt);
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
        return Objects.hash(id, principal, issuedAt, expiresAt);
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
        return "TicketGrantingSession[id=" + id
                + ", principal=" + principal
                + ", issuedAt=" + issuedAt
                + ", expiresAt=" + expiresAt + "]";
    }
}
