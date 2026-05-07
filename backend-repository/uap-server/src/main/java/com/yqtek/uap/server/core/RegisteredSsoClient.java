package com.yqtek.uap.server.core;

import java.util.Objects;

public class RegisteredSsoClient {
    private final String id;
    private final String name;
    private final String serviceId;
    private final String loginPageUrl;

    /**
     * 创建 RegisteredSsoClient 对象
     *
     * @param: id
     * @param: name
     * @param: serviceId
     * @param: loginPageUrl
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public RegisteredSsoClient(String id, String name, String serviceId, String loginPageUrl) {
        this.id = id;
        this.name = name;
        this.serviceId = serviceId;
        this.loginPageUrl = loginPageUrl;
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
     * 获取名称
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getName() {
        return name;
    }

    /**
     * 获取服务标识
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getServiceId() {
        return serviceId;
    }

    /**
     * 获取登录页地址
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getLoginPageUrl() {
        return loginPageUrl;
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
        if (!(o instanceof RegisteredSsoClient that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(serviceId, that.serviceId)
                && Objects.equals(loginPageUrl, that.loginPageUrl);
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
        return Objects.hash(id, name, serviceId, loginPageUrl);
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
        return "RegisteredSsoClient[id=" + id
                + ", name=" + name
                + ", serviceId=" + serviceId
                + ", loginPageUrl=" + loginPageUrl + "]";
    }
}
