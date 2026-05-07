package com.yqtek.uap.server.service;

import com.yqtek.uap.server.config.UapSsoProperties;
import com.yqtek.uap.server.core.AuthenticatedUser;
import com.yqtek.uap.server.core.CasPrincipal;
import com.yqtek.uap.server.core.SsoException;
import org.apereo.cas.authentication.principal.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserAuthenticator {

    private static final String BCRYPT_PREFIX = "{bcrypt}";
    private static final String NOOP_PREFIX = "{noop}";

    private final UapSsoProperties properties;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 创建 UserAuthenticator 对象
     *
     * @param: properties
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public UserAuthenticator(UapSsoProperties properties) {
        this.properties = properties;
    }

    /**
     * 校验用户名和密码
     *
     * @param: username
     * @param: password
     * @return: com.yqtek.uap.server.core.AuthenticatedUser
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public AuthenticatedUser authenticate(String username, String password) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new SsoException(HttpStatus.UNAUTHORIZED, "Username or password is empty");
        }

        UapSsoProperties.User user = properties.getUsers().get(username.trim());
        if (user == null || !matches(password, user.getPassword())) {
            throw new SsoException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        Map<String, List<Object>> attributes = new LinkedHashMap<>(user.getAttributes());
        if (StringUtils.hasText(user.getDisplayName())) {
            attributes.putIfAbsent("displayName", List.of(user.getDisplayName()));
        }

        Principal principal = new CasPrincipal(username.trim(), attributes);
        return new AuthenticatedUser(username.trim(), user.getDisplayName(), principal);
    }

    /**
     * 校验服务地址是否匹配注册规则
     *
     * @param: rawPassword
     * @param: storedPassword
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private boolean matches(String rawPassword, String storedPassword) {
        if (!StringUtils.hasText(storedPassword)) {
            return false;
        }
        if (storedPassword.startsWith(BCRYPT_PREFIX)) {
            return passwordEncoder.matches(rawPassword, storedPassword.substring(BCRYPT_PREFIX.length()));
        }
        if (storedPassword.startsWith(NOOP_PREFIX)) {
            return rawPassword.equals(storedPassword.substring(NOOP_PREFIX.length()));
        }
        return rawPassword.equals(storedPassword);
    }
}
