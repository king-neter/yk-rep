package com.yqtek.uap.auth.cas;

import com.yqtek.uap.auth.authentication.model.AuthenticatedUser;
import com.yqtek.uap.auth.authentication.service.UserAuthenticator;
import com.yqtek.uap.auth.common.exception.SsoException;
import org.apereo.cas.authentication.AuthenticationHandlerExecutionResult;
import org.apereo.cas.authentication.DefaultAuthenticationHandlerExecutionResult;
import org.apereo.cas.authentication.credential.UsernamePasswordCredential;
import org.apereo.cas.authentication.handler.support.AbstractUsernamePasswordAuthenticationHandler;
import org.apereo.cas.authentication.principal.PrincipalFactory;
import org.apereo.cas.services.ServicesManager;

import javax.security.auth.login.FailedLoginException;

public class UapUsernamePasswordAuthenticationHandler extends AbstractUsernamePasswordAuthenticationHandler {

    public static final String NAME = "uapDatabaseAuthenticationHandler";

    private final UserAuthenticator userAuthenticator;

    public UapUsernamePasswordAuthenticationHandler(ServicesManager servicesManager,
                                                    PrincipalFactory principalFactory,
                                                    UserAuthenticator userAuthenticator) {
        super(NAME, servicesManager, principalFactory, 0);
        this.userAuthenticator = userAuthenticator;
    }

    @Override
    protected AuthenticationHandlerExecutionResult authenticateUsernamePasswordInternal(
            UsernamePasswordCredential credential,
            String originalPassword) throws Throwable {
        try {
            AuthenticatedUser user = userAuthenticator.authenticate(credential.getUsername(), originalPassword);
            return new DefaultAuthenticationHandlerExecutionResult(this, credential, user.getPrincipal());
        } catch (SsoException ex) {
            throw new FailedLoginException(ex.getMessage());
        }
    }
}
