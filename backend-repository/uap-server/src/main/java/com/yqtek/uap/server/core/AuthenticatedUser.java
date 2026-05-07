package com.yqtek.uap.server.core;

import org.apereo.cas.authentication.principal.Principal;

import java.util.Objects;

public class AuthenticatedUser {
    private final String username;
    private final String displayName;
    private final Principal principal;

    /**
     * 创建 AuthenticatedUser 对象
     *
     * @param: username
     * @param: displayName
     * @param: principal
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public AuthenticatedUser(String username, String displayName, Principal principal) {
        this.username = username;
        this.displayName = displayName;
        this.principal = principal;
    }

    /**
     * 获取用户名
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getUsername() {
        return username;
    }

    /**
     * 获取显示名称
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getDisplayName() {
        return displayName;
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
        if (!(o instanceof AuthenticatedUser that)) {
            return false;
        }
        return Objects.equals(username, that.username)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(principal, that.principal);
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
        return Objects.hash(username, displayName, principal);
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
        return "AuthenticatedUser[username=" + username
                + ", displayName=" + displayName
                + ", principal=" + principal + "]";
    }
}
