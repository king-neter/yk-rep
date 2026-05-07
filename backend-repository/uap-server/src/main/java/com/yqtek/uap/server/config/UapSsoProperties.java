package com.yqtek.uap.server.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "uap.sso")
public class UapSsoProperties {

    private String issuer = "http://localhost:8443";
    private String defaultLoginPageUrl = "http://localhost:5173/login";
    private Cookie cookie = new Cookie();
    private Ticket ticket = new Ticket();
    private Cors cors = new Cors();
    private Map<String, User> users = new LinkedHashMap<>();
    private List<Client> clients = new ArrayList<>();

    /**
     * 创建 UapSsoProperties 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public UapSsoProperties() {
        User admin = new User();
        admin.setPassword("123456");
        admin.setDisplayName("Administrator");
        Map<String, List<Object>> attributes = new LinkedHashMap<>();
        attributes.put("role", new ArrayList<>(List.of("ADMIN")));
        admin.setAttributes(attributes);
        users.put("admin", admin);
    }

    /**
     * 获取签发方
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * 设置签发方
     *
     * @param: issuer
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    /**
     * 获取默认登录页地址
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getDefaultLoginPageUrl() {
        return defaultLoginPageUrl;
    }

    /**
     * 设置默认登录页地址
     *
     * @param: defaultLoginPageUrl
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setDefaultLoginPageUrl(String defaultLoginPageUrl) {
        this.defaultLoginPageUrl = defaultLoginPageUrl;
    }

    /**
     * 获取Cookie 配置
     *
     * @return: com.yqtek.uap.server.config.UapSsoProperties.Cookie
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Cookie getCookie() {
        return cookie;
    }

    /**
     * 设置Cookie 配置
     *
     * @param: cookie
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setCookie(Cookie cookie) {
        this.cookie = cookie;
    }

    /**
     * 获取票据配置
     *
     * @return: com.yqtek.uap.server.config.UapSsoProperties.Ticket
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Ticket getTicket() {
        return ticket;
    }

    /**
     * 设置票据配置
     *
     * @param: ticket
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    /**
     * 获取跨域配置
     *
     * @return: com.yqtek.uap.server.config.UapSsoProperties.Cors
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Cors getCors() {
        return cors;
    }

    /**
     * 设置跨域配置
     *
     * @param: cors
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setCors(Cors cors) {
        this.cors = cors;
    }

    /**
     * 获取用户配置
     *
     * @return: java.util.Map<java.lang.String, com.yqtek.uap.server.config.UapSsoProperties.User>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Map<String, User> getUsers() {
        return users;
    }

    /**
     * 设置用户配置
     *
     * @param: users
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setUsers(Map<String, User> users) {
        this.users = users == null ? new LinkedHashMap<>() : users;
    }

    /**
     * 获取客户端配置
     *
     * @return: java.util.List<com.yqtek.uap.server.config.UapSsoProperties.Client>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public List<Client> getClients() {
        return clients;
    }

    /**
     * 设置客户端配置
     *
     * @param: clients
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setClients(List<Client> clients) {
        this.clients = clients == null ? new ArrayList<>() : clients;
    }

    public static class Cookie {
        private String name = "UAP_TGC";
        private boolean secure;
        private boolean httpOnly = true;
        private String sameSite = "Lax";
        private Duration maxAge = Duration.ofHours(8);

        /**
         * 获取名称
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getName() {
            return name;
        }

        /**
         * 设置名称
         *
         * @param: name
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * 判断安全属性
         *
         * @return: boolean
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public boolean isSecure() {
            return secure;
        }

        /**
         * 设置安全属性
         *
         * @param: secure
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setSecure(boolean secure) {
            this.secure = secure;
        }

        /**
         * 判断HttpOnly 属性
         *
         * @return: boolean
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public boolean isHttpOnly() {
            return httpOnly;
        }

        /**
         * 设置HttpOnly 属性
         *
         * @param: httpOnly
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setHttpOnly(boolean httpOnly) {
            this.httpOnly = httpOnly;
        }

        /**
         * 获取SameSite 属性
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getSameSite() {
            return sameSite;
        }

        /**
         * 设置SameSite 属性
         *
         * @param: sameSite
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setSameSite(String sameSite) {
            this.sameSite = sameSite;
        }

        /**
         * 获取最大有效期
         *
         * @return: java.time.Duration
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public Duration getMaxAge() {
            return maxAge;
        }

        /**
         * 设置最大有效期
         *
         * @param: maxAge
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setMaxAge(Duration maxAge) {
            this.maxAge = maxAge;
        }
    }

    public static class Ticket {
        private Duration ticketGrantingTicketTimeToLive = Duration.ofHours(8);
        private Duration serviceTicketTimeToLive = Duration.ofMinutes(2);

        /**
         * 获取票据授权会话有效期
         *
         * @return: java.time.Duration
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public Duration getTicketGrantingTicketTimeToLive() {
            return ticketGrantingTicketTimeToLive;
        }

        /**
         * 设置票据授权会话有效期
         *
         * @param: ticketGrantingTicketTimeToLive
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setTicketGrantingTicketTimeToLive(Duration ticketGrantingTicketTimeToLive) {
            this.ticketGrantingTicketTimeToLive = ticketGrantingTicketTimeToLive;
        }

        /**
         * 获取服务票据有效期
         *
         * @return: java.time.Duration
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public Duration getServiceTicketTimeToLive() {
            return serviceTicketTimeToLive;
        }

        /**
         * 设置服务票据有效期
         *
         * @param: serviceTicketTimeToLive
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setServiceTicketTimeToLive(Duration serviceTicketTimeToLive) {
            this.serviceTicketTimeToLive = serviceTicketTimeToLive;
        }
    }

    public static class Cors {
        private List<String> allowedOriginPatterns = new ArrayList<>(List.of("http://localhost:5173"));
        private List<String> allowedMethods = new ArrayList<>(List.of("GET", "POST", "OPTIONS"));
        private List<String> allowedHeaders = new ArrayList<>(List.of("*"));

        /**
         * 获取允许的来源规则
         *
         * @return: java.util.List<java.lang.String>
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public List<String> getAllowedOriginPatterns() {
            return allowedOriginPatterns;
        }

        /**
         * 设置允许的来源规则
         *
         * @param: allowedOriginPatterns
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setAllowedOriginPatterns(List<String> allowedOriginPatterns) {
            this.allowedOriginPatterns = allowedOriginPatterns;
        }

        /**
         * 获取允许的请求方法
         *
         * @return: java.util.List<java.lang.String>
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public List<String> getAllowedMethods() {
            return allowedMethods;
        }

        /**
         * 设置允许的请求方法
         *
         * @param: allowedMethods
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setAllowedMethods(List<String> allowedMethods) {
            this.allowedMethods = allowedMethods;
        }

        /**
         * 获取允许的请求头
         *
         * @return: java.util.List<java.lang.String>
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public List<String> getAllowedHeaders() {
            return allowedHeaders;
        }

        /**
         * 设置允许的请求头
         *
         * @param: allowedHeaders
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setAllowedHeaders(List<String> allowedHeaders) {
            this.allowedHeaders = allowedHeaders;
        }
    }

    public static class User {
        private String password;
        private String displayName;
        private Map<String, List<Object>> attributes = new LinkedHashMap<>();

        /**
         * 获取密码
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getPassword() {
            return password;
        }

        /**
         * 设置密码
         *
         * @param: password
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setPassword(String password) {
            this.password = password;
        }

        /**
         * 获取显示名称
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getDisplayName() {
            return displayName;
        }

        /**
         * 设置显示名称
         *
         * @param: displayName
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setDisplayName(String displayName) {
            this.displayName = displayName;
        }

        /**
         * 获取属性信息
         *
         * @return: java.util.Map<java.lang.String, java.util.List<java.lang.Object>>
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public Map<String, List<Object>> getAttributes() {
            return attributes;
        }

        /**
         * 设置属性信息
         *
         * @param: attributes
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setAttributes(Map<String, List<Object>> attributes) {
            this.attributes = attributes == null ? new LinkedHashMap<>() : attributes;
        }
    }

    public static class Client {
        private String id;
        private String name;
        private String serviceId;
        private String loginPageUrl;
        private boolean enabled = true;

        /**
         * 获取标识
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getId() {
            return id;
        }

        /**
         * 设置标识
         *
         * @param: id
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setId(String id) {
            this.id = id;
        }

        /**
         * 获取名称
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getName() {
            return name;
        }

        /**
         * 设置名称
         *
         * @param: name
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * 获取服务标识
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getServiceId() {
            return serviceId;
        }

        /**
         * 设置服务标识
         *
         * @param: serviceId
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        /**
         * 获取登录页地址
         *
         * @return: java.lang.String
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public String getLoginPageUrl() {
            return loginPageUrl;
        }

        /**
         * 设置登录页地址
         *
         * @param: loginPageUrl
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setLoginPageUrl(String loginPageUrl) {
            this.loginPageUrl = loginPageUrl;
        }

        /**
         * 判断启用状态
         *
         * @return: boolean
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public boolean isEnabled() {
            return enabled;
        }

        /**
         * 设置启用状态
         *
         * @param: enabled
         * @return: void
         * @author: king546455083@gmail.com
         * @date: 2026/5/6
         */
        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }
    }
}
