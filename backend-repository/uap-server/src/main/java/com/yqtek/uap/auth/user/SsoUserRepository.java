package com.yqtek.uap.auth.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class SsoUserRepository {

    private static final String FIND_USER_SQL = """
            select id, login_name, passowrd, name
            from t_uap_user
            where login_name = ?
              and status = 1
              and is_delete = 0
            limit 1
            """;
    private static final String FIND_ROLES_SQL = """
            select r.code
            from t_uap_user_role ur
            inner join t_uap_role r on r.id = ur.role_id
            where ur.user_id = ?
              and r.status = 1
            order by r.code
            """;

    private final JdbcTemplate jdbcTemplate;

    public SsoUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<SsoUserRecord> findEnabledByUsername(String username) {
        List<SsoUserRecord> users = jdbcTemplate.query(FIND_USER_SQL, (rs, rowNum) -> {
            String id = rs.getString("id");
            return new SsoUserRecord(
                    id,
                    rs.getString("login_name"),
                    rs.getString("passowrd"),
                    rs.getString("name"),
                    findAttributes(id));
        }, username);
        return users.stream().findFirst();
    }

    private Map<String, List<Object>> findAttributes(String userId) {
        Map<String, List<Object>> attributes = new LinkedHashMap<>();
        jdbcTemplate.query(FIND_ROLES_SQL, rs -> {
            String role = rs.getString("code");
            attributes.computeIfAbsent("role", ignored -> new ArrayList<>()).add(role);
        }, userId);
        return attributes;
    }
}
