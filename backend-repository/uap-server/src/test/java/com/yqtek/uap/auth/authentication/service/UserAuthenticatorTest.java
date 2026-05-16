package com.yqtek.uap.auth.authentication.service;

import com.yqtek.uap.auth.authentication.model.AuthenticatedUser;
import com.yqtek.uap.auth.common.exception.SsoException;
import com.yqtek.uap.auth.user.SsoUserRecord;
import com.yqtek.uap.auth.user.SsoUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserAuthenticatorTest {

    private final FakeSsoUserRepository userRepository = new FakeSsoUserRepository();
    private final UserAuthenticator authenticator = new UserAuthenticator(userRepository);

    @Test
    void authenticatesNoopPasswordAndBuildsCasPrincipal() {
        Map<String, List<Object>> attributes = new LinkedHashMap<>();
        attributes.put("department", List.of("platform"));
        userRepository.user = new SsoUserRecord(
                "1",
                "alice",
                "{noop}secret",
                "Alice Zhang",
                attributes);

        AuthenticatedUser user = authenticator.authenticate(" alice ", "secret");

        assertEquals("alice", user.getUsername());
        assertEquals("Alice Zhang", user.getDisplayName());
        assertEquals("alice", user.getPrincipal().getId());
        assertEquals(List.of("platform"), user.getPrincipal().getAttributes().get("department"));
        assertEquals(List.of("Alice Zhang"), user.getPrincipal().getAttributes().get("displayName"));
    }

    @Test
    void keepsExistingDisplayNameAttribute() {
        Map<String, List<Object>> attributes = new LinkedHashMap<>();
        attributes.put("displayName", List.of("Existing Name"));
        userRepository.user = new SsoUserRecord(
                "1",
                "alice",
                "secret",
                "Alice Zhang",
                attributes);

        AuthenticatedUser user = authenticator.authenticate("alice", "secret");

        assertEquals(List.of("Existing Name"), user.getPrincipal().getAttributes().get("displayName"));
    }

    @Test
    void rejectsMissingCredentials() {
        assertThrows(SsoException.class, () -> authenticator.authenticate("alice", " "));
    }

    @Test
    void rejectsUnknownUser() {
        assertThrows(SsoException.class, () -> authenticator.authenticate("alice", "secret"));
    }

    @Test
    void rejectsInvalidPassword() {
        userRepository.user = new SsoUserRecord(
                "1",
                "alice",
                "{noop}secret",
                "Alice Zhang",
                Map.of());

        assertThrows(SsoException.class, () -> authenticator.authenticate("alice", "wrong"));
    }

    @Test
    void rejectsBlankStoredPassword() {
        userRepository.user = new SsoUserRecord(
                "1",
                "alice",
                "",
                "Alice Zhang",
                Map.of());

        assertThrows(SsoException.class, () -> authenticator.authenticate("alice", "secret"));
    }

    @Test
    void supportsBcryptPasswordPrefix() {
        String encoded = "{bcrypt}" + new BCryptPasswordEncoder().encode("secret");
        userRepository.user = new SsoUserRecord(
                "1",
                "alice",
                encoded,
                "Alice Zhang",
                Map.of());

        AuthenticatedUser user = authenticator.authenticate("alice", "secret");

        assertEquals("alice", user.getUsername());
    }

    private static class FakeSsoUserRepository extends SsoUserRepository {
        private SsoUserRecord user;

        FakeSsoUserRepository() {
            super(null);
        }

        @Override
        public Optional<SsoUserRecord> findEnabledByUsername(String username) {
            return Optional.ofNullable(user)
                    .filter(record -> record.getUsername().equals(username));
        }
    }
}
