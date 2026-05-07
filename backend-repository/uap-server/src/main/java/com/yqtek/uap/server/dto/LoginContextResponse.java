package com.yqtek.uap.server.dto;

import java.util.Objects;

public class LoginContextResponse {
    private String issuer;
    private String service;
    private boolean serviceRegistered;
    private String clientId;
    private String clientName;
    private String loginPageUrl;

    /**
     * 创建 LoginContextResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginContextResponse() {
    }

    /**
     * 创建 LoginContextResponse 对象
     *
     * @param: issuer
     * @param: service
     * @param: serviceRegistered
     * @param: clientId
     * @param: clientName
     * @param: loginPageUrl
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginContextResponse(String issuer,
                                String service,
                                boolean serviceRegistered,
                                String clientId,
                                String clientName,
                                String loginPageUrl) {
        this.issuer = issuer;
        this.service = service;
        this.serviceRegistered = serviceRegistered;
        this.clientId = clientId;
        this.clientName = clientName;
        this.loginPageUrl = loginPageUrl;
    }

    /**
     * 获取签发方
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * 设置签发方
     *
     * @param: issuer
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setIssuer(String issuer) {
        this.issuer = issuer;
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
     * 判断服务注册状态
     *
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public boolean isServiceRegistered() {
        return serviceRegistered;
    }

    /**
     * 设置服务注册状态
     *
     * @param: serviceRegistered
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setServiceRegistered(boolean serviceRegistered) {
        this.serviceRegistered = serviceRegistered;
    }

    /**
     * 获取客户端标识
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * 设置客户端标识
     *
     * @param: clientId
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    /**
     * 获取客户端名称
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getClientName() {
        return clientName;
    }

    /**
     * 设置客户端名称
     *
     * @param: clientName
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setClientName(String clientName) {
        this.clientName = clientName;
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
     * 设置登录页地址
     *
     * @param: loginPageUrl
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setLoginPageUrl(String loginPageUrl) {
        this.loginPageUrl = loginPageUrl;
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
        if (!(o instanceof LoginContextResponse that)) {
            return false;
        }
        return serviceRegistered == that.serviceRegistered
                && Objects.equals(issuer, that.issuer)
                && Objects.equals(service, that.service)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(clientName, that.clientName)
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
        return Objects.hash(issuer, service, serviceRegistered, clientId, clientName, loginPageUrl);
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
        return "LoginContextResponse[issuer=" + issuer
                + ", service=" + service
                + ", serviceRegistered=" + serviceRegistered
                + ", clientId=" + clientId
                + ", clientName=" + clientName
                + ", loginPageUrl=" + loginPageUrl + "]";
    }
}
