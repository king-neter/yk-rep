package com.yqtek.uap.server.web;

import com.yqtek.uap.server.core.ServiceTicket;
import com.yqtek.uap.server.core.ValidationOutcome;
import com.yqtek.uap.server.service.RedirectUrlBuilder;
import com.yqtek.uap.server.service.SsoClientRegistry;
import com.yqtek.uap.server.service.SsoFacade;
import com.yqtek.uap.server.service.TicketRegistry;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apereo.cas.authentication.principal.Principal;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

import java.util.List;
import java.util.Map;

@RestController
public class CasProtocolController {

    private final SsoFacade ssoFacade;
    private final SsoClientRegistry clientRegistry;
    private final TicketRegistry ticketRegistry;
    private final RedirectUrlBuilder redirectUrlBuilder;

    /**
     * 创建 CasProtocolController 对象
     *
     * @param: ssoFacade
     * @param: clientRegistry
     * @param: ticketRegistry
     * @param: redirectUrlBuilder
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public CasProtocolController(SsoFacade ssoFacade,
                                 SsoClientRegistry clientRegistry,
                                 TicketRegistry ticketRegistry,
                                 RedirectUrlBuilder redirectUrlBuilder) {
        this.ssoFacade = ssoFacade;
        this.clientRegistry = clientRegistry;
        this.ticketRegistry = ticketRegistry;
        this.redirectUrlBuilder = redirectUrlBuilder;
    }

    /**
     * 处理登录请求
     *
     * @param: service
     * @param: request
     * @return: org.springframework.http.ResponseEntity<java.lang.Void>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping("/login")
    public ResponseEntity<Void> login(@RequestParam(required = false) String service,
                                      HttpServletRequest request) {
        if (service != null && !service.isBlank()) {
            clientRegistry.requireByService(service);
            return ssoFacade.currentSession(request)
                    .map(session -> {
                        ServiceTicket ticket = ticketRegistry.createServiceTicket(session, service);
                        return redirect(redirectUrlBuilder.withTicket(service, ticket.getId()));
                    })
                    .orElseGet(() -> redirect(ssoFacade.loginRedirectUrl(service)));
        }
        return redirect(ssoFacade.loginRedirectUrl(null));
    }

    /**
     * 处理 CAS 服务票据校验
     *
     * @param: service
     * @param: ticket
     * @return: org.springframework.http.ResponseEntity<java.lang.String>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping(path = {"/serviceValidate", "/p3/serviceValidate"}, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> serviceValidate(@RequestParam String service,
                                                  @RequestParam String ticket) {
        ValidationOutcome outcome = ticketRegistry.consumeServiceTicket(ticket, service);
        return ResponseEntity.ok(outcome.isSuccess()
                ? successXml(outcome.getPrincipal())
                : failureXml(outcome.getCode(), outcome.getMessage()));
    }

    /**
     * 处理退出登录
     *
     * @param: service
     * @param: request
     * @param: response
     * @return: org.springframework.http.ResponseEntity<java.lang.Void>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @GetMapping("/logout")
    public ResponseEntity<Void> logout(@RequestParam(required = false) String service,
                                       HttpServletRequest request,
                                       HttpServletResponse response) {
        ssoFacade.logout(request, response);
        if (service != null && !service.isBlank()) {
            return redirect(service);
        }
        return ResponseEntity.noContent().build();
    }

    /**
     * 处理 POST 退出登录
     *
     * @param: request
     * @param: response
     * @return: org.springframework.http.ResponseEntity<java.lang.Void>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @PostMapping("/logout")
    public ResponseEntity<Void> logoutPost(HttpServletRequest request, HttpServletResponse response) {
        ssoFacade.logout(request, response);
        return ResponseEntity.noContent().build();
    }

    /**
     * 构建重定向响应
     *
     * @param: location
     * @return: org.springframework.http.ResponseEntity<java.lang.Void>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private ResponseEntity<Void> redirect(String location) {
        return ResponseEntity.status(302)
                .header(HttpHeaders.LOCATION, location)
                .build();
    }

    /**
     * 生成 CAS 校验成功 XML
     *
     * @param: principal
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private String successXml(Principal principal) {
        StringBuilder xml = new StringBuilder();
        xml.append("""
                <cas:serviceResponse xmlns:cas="http://www.yale.edu/tp/cas">
                  <cas:authenticationSuccess>
                    <cas:user>""")
                .append(escape(principal.getId()))
                .append("""
                </cas:user>
                    <cas:attributes>
                """);
        for (Map.Entry<String, List<Object>> entry : principal.getAttributes().entrySet()) {
            for (Object value : entry.getValue()) {
                xml.append("      <cas:")
                        .append(escapeElementName(entry.getKey()))
                        .append(">")
                        .append(escape(String.valueOf(value)))
                        .append("</cas:")
                        .append(escapeElementName(entry.getKey()))
                        .append(">\n");
            }
        }
        xml.append("""
                    </cas:attributes>
                  </cas:authenticationSuccess>
                </cas:serviceResponse>
                """);
        return xml.toString();
    }

    /**
     * 生成 CAS 校验失败 XML
     *
     * @param: code
     * @param: message
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private String failureXml(String code, String message) {
        return """
                <cas:serviceResponse xmlns:cas="http://www.yale.edu/tp/cas">
                  <cas:authenticationFailure code="%s">%s</cas:authenticationFailure>
                </cas:serviceResponse>
                """.formatted(escape(code), escape(message));
    }

    /**
     * 转义 XML 文本
     *
     * @param: value
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private String escape(String value) {
        return HtmlUtils.htmlEscape(value == null ? "" : value);
    }

    /**
     * 转义 XML 元素名称
     *
     * @param: value
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private String escapeElementName(String value) {
        return value == null ? "attribute" : value.replaceAll("[^A-Za-z0-9_.-]", "_");
    }
}
