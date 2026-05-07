package com.yqtek.uap.server.service;

import com.yqtek.uap.server.config.UapSsoProperties;
import com.yqtek.uap.server.core.ServiceTicket;
import com.yqtek.uap.server.core.TicketGrantingSession;
import com.yqtek.uap.server.core.ValidationOutcome;
import org.apereo.cas.authentication.principal.Principal;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TicketRegistry {

    private final UapSsoProperties properties;
    private final SecureRandom secureRandom = new SecureRandom();
    private final Map<String, TicketGrantingSession> ticketGrantingTickets = new ConcurrentHashMap<>();
    private final Map<String, ServiceTicket> serviceTickets = new ConcurrentHashMap<>();

    /**
     * 创建 TicketRegistry 对象
     *
     * @param: properties
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public TicketRegistry(UapSsoProperties properties) {
        this.properties = properties;
    }

    /**
     * 创建票据授权会话
     *
     * @param: principal
     * @return: com.yqtek.uap.server.core.TicketGrantingSession
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public TicketGrantingSession createTicketGrantingTicket(Principal principal) {
        cleanup();
        Instant now = Instant.now();
        TicketGrantingSession session = new TicketGrantingSession(
                "TGT-" + randomToken(),
                principal,
                now,
                now.plus(properties.getTicket().getTicketGrantingTicketTimeToLive()));
        ticketGrantingTickets.put(session.getId(), session);
        return session;
    }

    /**
     * 查询票据授权会话
     *
     * @param: ticketGrantingTicketId
     * @return: java.util.Optional<com.yqtek.uap.server.core.TicketGrantingSession>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Optional<TicketGrantingSession> getTicketGrantingTicket(String ticketGrantingTicketId) {
        cleanup();
        TicketGrantingSession session = ticketGrantingTickets.get(ticketGrantingTicketId);
        if (session == null || session.isExpired(Instant.now())) {
            return Optional.empty();
        }
        return Optional.of(session);
    }

    /**
     * 删除票据授权会话
     *
     * @param: ticketGrantingTicketId
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void deleteTicketGrantingTicket(String ticketGrantingTicketId) {
        if (ticketGrantingTicketId == null) {
            return;
        }
        ticketGrantingTickets.remove(ticketGrantingTicketId);
        serviceTickets.values().removeIf(ticket -> ticket.getTicketGrantingTicketId().equals(ticketGrantingTicketId));
    }

    /**
     * 创建服务票据
     *
     * @param: session
     * @param: service
     * @return: com.yqtek.uap.server.core.ServiceTicket
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ServiceTicket createServiceTicket(TicketGrantingSession session, String service) {
        cleanup();
        Instant now = Instant.now();
        ServiceTicket ticket = new ServiceTicket(
                "ST-" + randomToken(),
                session.getId(),
                service,
                session.getPrincipal(),
                now,
                now.plus(properties.getTicket().getServiceTicketTimeToLive()));
        serviceTickets.put(ticket.getId(), ticket);
        return ticket;
    }

    /**
     * 消费并校验服务票据
     *
     * @param: ticketId
     * @param: service
     * @return: com.yqtek.uap.server.core.ValidationOutcome
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ValidationOutcome consumeServiceTicket(String ticketId, String service) {
        cleanup();
        ServiceTicket ticket = serviceTickets.remove(ticketId);
        if (ticket == null) {
            return ValidationOutcome.failure("INVALID_TICKET", "Ticket is not recognized");
        }
        if (ticket.isExpired(Instant.now())) {
            return ValidationOutcome.failure("INVALID_TICKET", "Ticket has expired");
        }
        if (!ticket.getService().equals(service)) {
            return ValidationOutcome.failure("INVALID_SERVICE", "Ticket is not valid for the requested service");
        }
        return ValidationOutcome.success(ticket.getPrincipal(), ticket.getService());
    }

    /**
     * 清理已过期票据
     *
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private void cleanup() {
        Instant now = Instant.now();
        ticketGrantingTickets.values().removeIf(session -> session.isExpired(now));
        serviceTickets.values().removeIf(ticket -> ticket.isExpired(now));
    }

    /**
     * 生成随机票据值
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    private String randomToken() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
