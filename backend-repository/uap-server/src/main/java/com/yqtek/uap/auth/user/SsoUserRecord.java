package com.yqtek.uap.auth.user;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SsoUserRecord {

    private final String id;
    private final String username;
    private final String password;
    private final String displayName;
    private final Map<String, List<Object>> attributes;

    public SsoUserRecord(String id,
                         String username,
                         String password,
                         String displayName,
                         Map<String, List<Object>> attributes) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.displayName = displayName;
        this.attributes = attributes;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Map<String, List<Object>> getAttributes() {
        return attributes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SsoUserRecord that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(username, that.username)
                && Objects.equals(password, that.password)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(attributes, that.attributes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, password, displayName, attributes);
    }
}
