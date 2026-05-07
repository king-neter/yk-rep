package com.yqtek.uap.server.web;

import com.yqtek.uap.server.config.UapSsoProperties;
import com.yqtek.uap.server.core.LoginOutcome;
import com.yqtek.uap.server.core.RegisteredSsoClient;
import com.yqtek.uap.server.core.ServiceTicket;
import com.yqtek.uap.server.core.ValidationOutcome;
import com.yqtek.uap.server.service.RedirectUrlBuilder;
import com.yqtek.uap.server.service.SsoClientRegistry;
import com.yqtek.uap.server.service.SsoFacade;
import com.yqtek.uap.server.service.TicketRegistry;
import com.yqtek.uap.server.dto.LoginContextResponse;
import com.yqtek.uap.server.dto.LoginRequest;
import com.yqtek.uap.server.dto.LoginResponse;
import com.yqtek.uap.server.dto.PrincipalResponse;
import com.yqtek.uap.server.dto.ServiceTicketRequest;
import com.yqtek.uap.server.dto.ServiceTicketResponse;
import com.yqtek.uap.server.dto.ValidateResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apereo.cas.authentication.principal.Principal;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class SsoApiController {

    private final UapSsoProperties properties;
    private final SsoFacade ssoFacade;
    private final SsoClientRegistry clientRegistry;
    private final TicketRegistry ticketRegistry;
    private final RedirectUrlBuilder redirectUrlBuilder;

    /**
     * 创建 SsoApiController 对象
     *
     * @param: properties
     * @param: ssoFacade
     * @param: clientRegistry
     * @param: ticketRegistry
     * @param: redirectUrlBuilder
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public SsoApiController(UapSsoProperties properties,
                            SsoFacade ssoFacade,
                            SsoClientRegistry clientRegistry,
                            TicketRegistry ticketRegistry,
                            RedirectUrlBuilder redirectUrlBuilder) {
        this.properties = properties;
        this.ssoFacade = ssoFacade;
        this.clientRegistry = clientRegistry;
        this.ticketRegistry = ticketRegistry;
        this.redirectUrlBuilder = redirectUrlBuilder;
    }

    /**
     * 查询单点登录上下文
     *
     * @param: service
     * @return: com.yqtek.uap.server.dto.LoginContextResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping("/sso/context")
    public LoginContextResponse context(@RequestParam(required = false) String service) {
        Optional<RegisteredSsoClient> client = clientRegistry.findByService(service);
        String loginPageUrl = redirectUrlBuilder.loginPage(clientRegistry.loginPageFor(service), service, properties.getIssuer());
        return new LoginContextResponse(
                properties.getIssuer(),
                service,
                client.isPresent(),
                client.map(RegisteredSsoClient::getId).orElse(null),
                client.map(RegisteredSsoClient::getName).orElse(null),
                loginPageUrl);
    }

    /**
     * 处理登录请求
     *
     * @param: request
     * @param: response
     * @return: com.yqtek.uap.server.dto.LoginResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @PostMapping({"/sso/login", "/auth/login"})
    public LoginResponse login(@RequestBody LoginRequest request,
                               HttpServletResponse response) {
        LoginOutcome outcome = ssoFacade.login(request.getUsername(), request.getPassword(), request.getService(), response);
        return new LoginResponse(
                "success",
                PrincipalResponse.from(outcome.getPrincipal()),
                outcome.getTicketGrantingTicketExpiresAt(),
                outcome.getServiceTicket(),
                outcome.getRedirectUrl());
    }

    /**
     * 查询当前登录用户信息
     *
     * @param: request
     * @return: com.yqtek.uap.server.dto.PrincipalResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping("/sso/me")
    public PrincipalResponse me(HttpServletRequest request) {
        Principal principal = ssoFacade.requireCurrentPrincipal(request);
        return PrincipalResponse.from(principal);
    }

    /**
     * 签发当前用户的服务票据
     *
     * @param: request
     * @param: httpRequest
     * @return: com.yqtek.uap.server.dto.ServiceTicketResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @PostMapping("/sso/service-ticket")
    public ServiceTicketResponse serviceTicket(@RequestBody ServiceTicketRequest request,
                                               HttpServletRequest httpRequest) {
        ServiceTicket ticket = ssoFacade.issueServiceTicket(httpRequest, request.getService());
        return new ServiceTicketResponse(
                "success",
                ticket.getId(),
                redirectUrlBuilder.withTicket(request.getService(), ticket.getId()));
    }

    /**
     * 处理退出登录
     *
     * @param: request
     * @param: response
     * @return: java.lang.Object
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @PostMapping("/sso/logout")
    public Object logout(HttpServletRequest request, HttpServletResponse response) {
        ssoFacade.logout(request, response);
        return java.util.Map.of("status", "success");
    }

    /**
     * 校验服务票据
     *
     * @param: service
     * @param: ticket
     * @return: com.yqtek.uap.server.dto.ValidateResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping("/sso/validate")
    public ValidateResponse validate(@RequestParam String service, @RequestParam String ticket) {
        ValidationOutcome outcome = ticketRegistry.consumeServiceTicket(ticket, service);
        return new ValidateResponse(
                outcome.isSuccess(),
                outcome.getPrincipal() == null ? null : PrincipalResponse.from(outcome.getPrincipal()),
                outcome.getCode(),
                outcome.getMessage());
    }
}
