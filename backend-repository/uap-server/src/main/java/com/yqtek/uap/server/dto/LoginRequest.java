package com.yqtek.uap.server.dto;

import java.util.Objects;

public class LoginRequest {
    private String username;
    private String password;
    private String service;

    /**
     * 创建 LoginRequest 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginRequest() {
    }

    /**
     * 创建 LoginRequest 对象
     *
     * @param: username
     * @param: password
     * @param: service
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginRequest(String username, String password, String service) {
        this.username = username;
        this.password = password;
        this.service = service;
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
     * 设置用户名
     *
     * @param: username
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * 获取密码
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置密码
     *
     * @param: password
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setPassword(String password) {
        this.password = password;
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
     * 设置服务地址
     *
     * @param: service
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setService(String service) {
        this.service = service;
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
        if (!(o instanceof LoginRequest that)) {
            return false;
        }
        return Objects.equals(username, that.username)
                && Objects.equals(password, that.password)
                && Objects.equals(service, that.service);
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
        return Objects.hash(username, password, service);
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
        return "LoginRequest[username=" + username
                + ", password=" + password
                + ", service=" + service + "]";
    }
}
