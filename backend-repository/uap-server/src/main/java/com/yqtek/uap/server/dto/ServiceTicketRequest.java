package com.yqtek.uap.server.dto;

import java.util.Objects;

public class ServiceTicketRequest {
    private String service;

    /**
     * 创建 ServiceTicketRequest 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicketRequest() {
    }

    /**
     * 创建 ServiceTicketRequest 对象
     *
     * @param: service
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicketRequest(String service) {
        this.service = service;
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
        if (!(o instanceof ServiceTicketRequest that)) {
            return false;
        }
        return Objects.equals(service, that.service);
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
        return Objects.hash(service);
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
        return "ServiceTicketRequest[service=" + service + "]";
    }
}
