package com.yqtek.uap.auth.authentication.service;

import com.yqtek.uap.auth.authentication.model.AuthenticatedUser;
import com.yqtek.uap.auth.cas.principal.CasPrincipal;
import com.yqtek.uap.auth.common.exception.SsoException;
import com.yqtek.uap.auth.common.exception.SsoResponseCode;
import com.yqtek.uap.auth.user.SsoUserRecord;
import com.yqtek.uap.auth.user.SsoUserRepository;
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

    private final SsoUserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 鍒涘缓 UserAuthenticator 瀵硅薄
     *
     * @param: userRepository
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public UserAuthenticator(SsoUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 鏍￠獙鐢ㄦ埛鍚嶅拰瀵嗙爜
     *
     * @param: username
     * @param: password
     * @return: com.yqtek.uap.auth.authentication.model.AuthenticatedUser
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public AuthenticatedUser authenticate(String username, String password) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new SsoException(HttpStatus.UNAUTHORIZED, SsoResponseCode.CREDENTIALS_REQUIRED);
        }

        String normalizedUsername = username.trim();
        SsoUserRecord user = userRepository.findEnabledByUsername(normalizedUsername).orElse(null);
        if (user == null || !matches(password, user.getPassword())) {
            throw new SsoException(HttpStatus.UNAUTHORIZED, SsoResponseCode.INVALID_CREDENTIALS);
        }

        Map<String, List<Object>> attributes = new LinkedHashMap<>(user.getAttributes());
        if (StringUtils.hasText(user.getDisplayName())) {
            attributes.putIfAbsent("displayName", List.of(user.getDisplayName()));
        }

        Principal principal = new CasPrincipal(normalizedUsername, attributes);
        return new AuthenticatedUser(normalizedUsername, user.getDisplayName(), principal);
    }

    /**
     * 鏍￠獙鏈嶅姟鍦板潃鏄惁鍖归厤娉ㄥ唽瑙勫垯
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
