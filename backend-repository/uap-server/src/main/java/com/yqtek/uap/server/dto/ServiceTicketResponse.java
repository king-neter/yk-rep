package com.yqtek.uap.server.dto;

import java.util.Objects;

public class ServiceTicketResponse {
    private String status;
    private String serviceTicket;
    private String redirectUrl;

    /**
     * 创建 ServiceTicketResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicketResponse() {
    }

    /**
     * 创建 ServiceTicketResponse 对象
     *
     * @param: status
     * @param: serviceTicket
     * @param: redirectUrl
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicketResponse(String status, String serviceTicket, String redirectUrl) {
        this.status = status;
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
        if (!(o instanceof ServiceTicketResponse that)) {
            return false;
        }
        return Objects.equals(status, that.status)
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
        return Objects.hash(status, serviceTicket, redirectUrl);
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
        return "ServiceTicketResponse[status=" + status
                + ", serviceTicket=" + serviceTicket
                + ", redirectUrl=" + redirectUrl + "]";
    }
}
