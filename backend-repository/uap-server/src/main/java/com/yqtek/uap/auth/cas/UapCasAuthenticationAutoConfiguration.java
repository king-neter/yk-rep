package com.yqtek.uap.auth.cas;

import com.yqtek.uap.auth.authentication.service.UserAuthenticator;
import com.yqtek.uap.auth.user.SsoUserRepository;
import com.zaxxer.hikari.HikariDataSource;
import org.apereo.cas.authentication.AuthenticationEventExecutionPlanConfigurer;
import org.apereo.cas.authentication.principal.DefaultPrincipalFactory;
import org.apereo.cas.authentication.principal.PrincipalFactory;
import org.apereo.cas.services.ServicesManager;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@AutoConfiguration
@EnableConfigurationProperties(DataSourceProperties.class)
public class UapCasAuthenticationAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public DataSource uapDataSource(DataSourceProperties dataSourceProperties) {
        return dataSourceProperties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean
    @ConditionalOnMissingBean
    public JdbcTemplate uapJdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public SsoUserRepository uapSsoUserRepository(JdbcTemplate jdbcTemplate) {
        return new SsoUserRepository(jdbcTemplate);
    }

    @Bean
    public UserAuthenticator uapUserAuthenticator(SsoUserRepository userRepository) {
        return new UserAuthenticator(userRepository);
    }

    @Bean
    public PrincipalFactory uapPrincipalFactory() {
        return new DefaultPrincipalFactory();
    }

    @Bean
    public UapUsernamePasswordAuthenticationHandler uapUsernamePasswordAuthenticationHandler(
            ServicesManager servicesManager,
            PrincipalFactory uapPrincipalFactory,
            UserAuthenticator userAuthenticator) {
        return new UapUsernamePasswordAuthenticationHandler(servicesManager, uapPrincipalFactory, userAuthenticator);
    }

    @Bean
    public AuthenticationEventExecutionPlanConfigurer uapAuthenticationEventExecutionPlanConfigurer(
            UapUsernamePasswordAuthenticationHandler authenticationHandler) {
        return plan -> plan.registerAuthenticationHandler(authenticationHandler);
    }
}
