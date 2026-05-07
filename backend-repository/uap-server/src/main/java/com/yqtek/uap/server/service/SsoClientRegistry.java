package com.yqtek.uap.server.service;

import com.yqtek.uap.server.config.UapSsoProperties;
import com.yqtek.uap.server.core.RegisteredSsoClient;
import com.yqtek.uap.server.core.SsoException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

@Service
public class SsoClientRegistry {

    private final UapSsoProperties properties;

    /**
     * 创建 SsoClientRegistry 对象
     *
     * @param: properties
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public SsoClientRegistry(UapSsoProperties properties) {
        this.properties = properties;
    }

    /**
     * 根据服务地址查询已注册客户端
     *
     * @param: serviceUrl
     * @return: java.util.Optional<com.yqtek.uap.server.core.RegisteredSsoClient>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Optional<RegisteredSsoClient> findByService(String serviceUrl) {
        if (!StringUtils.hasText(serviceUrl)) {
            return Optional.empty();
        }
        return properties.getClients().stream()
                .filter(UapSsoProperties.Client::isEnabled)
                .filter(client -> matches(client.getServiceId(), serviceUrl))
                .findFirst()
                .map(client -> new RegisteredSsoClient(
                        client.getId(),
                        client.getName(),
                        client.getServiceId(),
                        client.getLoginPageUrl()));
    }

    /**
     * 根据服务地址获取已注册客户端
     *
     * @param: serviceUrl
     * @return: com.yqtek.uap.server.core.RegisteredSsoClient
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public RegisteredSsoClient requireByService(String serviceUrl) {
        return findByService(serviceUrl)
                .orElseThrow(() -> new SsoException(HttpStatus.BAD_REQUEST, "Service is not registered: " + serviceUrl));
    }

    /**
     * 查询服务对应的登录页面地址
     *
     * @param: serviceUrl
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String loginPageFor(String serviceUrl) {
        return findByService(serviceUrl)
                .map(RegisteredSsoClient::getLoginPageUrl)
                .filter(StringUtils::hasText)
                .orElse(properties.getDefaultLoginPageUrl());
    }

    /**
     * 校验服务地址是否匹配注册规则
     *
     * @param: serviceId
     * @param: serviceUrl
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private boolean matches(String serviceId, String serviceUrl) {
        if (!StringUtils.hasText(serviceId)) {
            return false;
        }
        try {
            return Pattern.matches(serviceId, serviceUrl);
        } catch (PatternSyntaxException exception) {
            throw new SsoException(HttpStatus.INTERNAL_SERVER_ERROR, "Invalid service registry pattern: " + serviceId);
        }
    }
}
