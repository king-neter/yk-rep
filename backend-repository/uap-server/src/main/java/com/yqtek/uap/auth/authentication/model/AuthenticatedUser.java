package com.yqtek.uap.auth.authentication.model;

import org.apereo.cas.authentication.principal.Principal;

import java.util.Objects;

public class AuthenticatedUser {
    private final String username;
    private final String displayName;
    private final Principal principal;

    /**
     * 鍒涘缓 AuthenticatedUser 瀵硅薄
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
     * 鑾峰彇鐢ㄦ埛鍚?     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getUsername() {
        return username;
    }

    /**
     * 鑾峰彇鏄剧ず鍚嶇О
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * 鑾峰彇涓讳綋淇℃伅
     *
     * @return: org.apereo.cas.authentication.principal.Principal
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Principal getPrincipal() {
        return principal;
    }

    /**
     * 姣旇緝瀵硅薄鏄惁鐩哥瓑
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
     * 鐢熸垚鍝堝笇鍊?     *
     * @return: int
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public int hashCode() {
        return Objects.hash(username, displayName, principal);
    }

    /**
     * 杞崲涓哄瓧绗︿覆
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
