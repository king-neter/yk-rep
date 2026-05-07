package com.yqtek.uap.server.service;

import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class RedirectUrlBuilder {

    /**
     * 生成携带服务票据的跳转地址
     *
     * @param: service
     * @param: ticket
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String withTicket(String service, String ticket) {
        return UriComponentsBuilder.fromUriString(service)
                .replaceQueryParam("ticket", ticket)
                .build()
                .toUriString();
    }

    /**
     * 生成登录页面地址
     *
     * @param: loginPageUrl
     * @param: service
     * @param: issuer
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String loginPage(String loginPageUrl, String service, String issuer) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(loginPageUrl);
        if (service != null && !service.isBlank()) {
            builder.replaceQueryParam("service", service);
        }
        builder.replaceQueryParam("issuer", issuer);
        return builder.build().toUriString();
    }
}
