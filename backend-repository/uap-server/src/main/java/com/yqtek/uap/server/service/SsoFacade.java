package com.yqtek.uap.server.service;

import com.yqtek.uap.server.config.UapSsoProperties;
import com.yqtek.uap.server.core.AuthenticatedUser;
import com.yqtek.uap.server.core.LoginOutcome;
import com.yqtek.uap.server.core.ServiceTicket;
import com.yqtek.uap.server.core.SsoException;
import com.yqtek.uap.server.core.TicketGrantingSession;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apereo.cas.authentication.principal.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;

@Service
public class SsoFacade {

    private final UapSsoProperties properties;
    private final UserAuthenticator userAuthenticator;
    private final SsoClientRegistry clientRegistry;
    private final TicketRegistry ticketRegistry;
    private final TicketCookieSupport cookieSupport;
    private final RedirectUrlBuilder redirectUrlBuilder;

    /**
     * 创建 SsoFacade 对象
     *
     * @param: properties
     * @param: userAuthenticator
     * @param: clientRegistry
     * @param: ticketRegistry
     * @param: cookieSupport
     * @param: redirectUrlBuilder
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public SsoFacade(UapSsoProperties properties,
                     UserAuthenticator userAuthenticator,
                     SsoClientRegistry clientRegistry,
                     TicketRegistry ticketRegistry,
                     TicketCookieSupport cookieSupport,
                     RedirectUrlBuilder redirectUrlBuilder) {
        this.properties = properties;
        this.userAuthenticator = userAuthenticator;
        this.clientRegistry = clientRegistry;
        this.ticketRegistry = ticketRegistry;
        this.cookieSupport = cookieSupport;
        this.redirectUrlBuilder = redirectUrlBuilder;
    }

    /**
     * 处理登录请求
     *
     * @param: username
     * @param: password
     * @param: service
     * @param: response
     * @return: com.yqtek.uap.server.core.LoginOutcome
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public LoginOutcome login(String username,
                              String password,
                              String service,
                              HttpServletResponse response) {
        AuthenticatedUser user = userAuthenticator.authenticate(username, password);
        TicketGrantingSession session = ticketRegistry.createTicketGrantingTicket(user.getPrincipal());
        cookieSupport.write(response, session.getId());

        ServiceTicket serviceTicket = null;
        String redirectUrl = null;
        if (StringUtils.hasText(service)) {
            clientRegistry.requireByService(service);
            serviceTicket = ticketRegistry.createServiceTicket(session, service);
            redirectUrl = redirectUrlBuilder.withTicket(service, serviceTicket.getId());
        }

        return new LoginOutcome(
                user.getPrincipal(),
                session.getExpiresAt(),
                serviceTicket == null ? null : serviceTicket.getId(),
                redirectUrl);
    }

    /**
     * 获取当前登录主体信息
     *
     * @param: request
     * @return: org.apereo.cas.authentication.principal.Principal
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Principal requireCurrentPrincipal(HttpServletRequest request) {
        return currentSession(request)
                .map(TicketGrantingSession::getPrincipal)
                .orElseThrow(() -> new SsoException(HttpStatus.UNAUTHORIZED, "No active SSO session"));
    }

    /**
     * 查询当前票据会话
     *
     * @param: request
     * @return: java.util.Optional<com.yqtek.uap.server.core.TicketGrantingSession>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Optional<TicketGrantingSession> currentSession(HttpServletRequest request) {
        return cookieSupport.read(request)
                .flatMap(ticketRegistry::getTicketGrantingTicket);
    }

    /**
     * 签发服务票据
     *
     * @param: request
     * @param: service
     * @return: com.yqtek.uap.server.core.ServiceTicket
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicket issueServiceTicket(HttpServletRequest request, String service) {
        if (!StringUtils.hasText(service)) {
            throw new SsoException(HttpStatus.BAD_REQUEST, "Service is required");
        }
        clientRegistry.requireByService(service);
        TicketGrantingSession session = currentSession(request)
                .orElseThrow(() -> new SsoException(HttpStatus.UNAUTHORIZED, "No active SSO session"));
        return ticketRegistry.createServiceTicket(session, service);
    }

    /**
     * 处理退出登录
     *
     * @param: request
     * @param: response
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void logout(HttpServletRequest request, HttpServletResponse response) {
        cookieSupport.read(request).ifPresent(ticketRegistry::deleteTicketGrantingTicket);
        cookieSupport.clear(response);
    }

    /**
     * 执行 loginRedirectUrl 方法
     *
     * @param: service
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String loginRedirectUrl(String service) {
        return redirectUrlBuilder.loginPage(clientRegistry.loginPageFor(service), service, properties.getIssuer());
    }
}
