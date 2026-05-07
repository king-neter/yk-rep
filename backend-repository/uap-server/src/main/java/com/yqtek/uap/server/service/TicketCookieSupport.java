package com.yqtek.uap.server.service;

import com.yqtek.uap.server.config.UapSsoProperties;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

@Component
public class TicketCookieSupport {

    private final UapSsoProperties properties;

    /**
     * 创建 TicketCookieSupport 对象
     *
     * @param: properties
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public TicketCookieSupport(UapSsoProperties properties) {
        this.properties = properties;
    }

    /**
     * 读取票据 Cookie
     *
     * @param: request
     * @return: java.util.Optional<java.lang.String>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Optional<String> read(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return Optional.empty();
        }
        return Arrays.stream(cookies)
                .filter(cookie -> properties.getCookie().getName().equals(cookie.getName()))
                .map(Cookie::getValue)
                .findFirst();
    }

    /**
     * 写入票据 Cookie
     *
     * @param: response
     * @param: ticketGrantingTicketId
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void write(HttpServletResponse response, String ticketGrantingTicketId) {
        ResponseCookie cookie = ResponseCookie.from(properties.getCookie().getName(), ticketGrantingTicketId)
                .httpOnly(properties.getCookie().isHttpOnly())
                .secure(properties.getCookie().isSecure())
                .sameSite(properties.getCookie().getSameSite())
                .path("/")
                .maxAge(properties.getCookie().getMaxAge())
                .build();
        response.addHeader("Set-Cookie", cookie.toString());
    }

    /**
     * 清除票据 Cookie
     *
     * @param: response
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void clear(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from(properties.getCookie().getName(), "")
                .httpOnly(properties.getCookie().isHttpOnly())
                .secure(properties.getCookie().isSecure())
                .sameSite(properties.getCookie().getSameSite())
                .path("/")
                .maxAge(0)
                .build();
        response.addHeader("Set-Cookie", cookie.toString());
    }
}
