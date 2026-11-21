package com.csys.template.config;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.core.userdetails.UserDetails;

class DomainUserDetailsServiceTest {

    @Test
    void loadsApplicationAccountFromAccessControl() {
        PasswordJdbcTemplate jdbc = new PasswordJdbcTemplate("test-password");

        UserDetails user = new DomainUserDetailsService(jdbc).loadUserByUsername(" Admin ");

        assertEquals("admin", user.getUsername());
        assertTrue(new BCryptPasswordEncoder().matches(
                "test-password", user.getPassword().substring("{bcrypt}".length())));
        assertTrue(jdbc.sql.contains("dbo.[Access Control]"));
        assertTrue(jdbc.sql.contains("[username]"));
        assertTrue(jdbc.sql.contains("[password]"));
        assertArrayEquals(new Object[]{"admin"}, jdbc.arguments);
    }

    private static class PasswordJdbcTemplate extends JdbcTemplate {

        private final String password;
        private String sql;
        private Object[] arguments;

        PasswordJdbcTemplate(String password) {
            this.password = password;
        }

        @Override
        public <T> List<T> query(String sql, RowMapper<T> rowMapper, Object... args) {
            this.sql = sql;
            this.arguments = args;
            ResultSet resultSet = mock(ResultSet.class);
            try {
                when(resultSet.getString("password")).thenReturn(password);
                return Collections.singletonList(rowMapper.mapRow(resultSet, 0));
            } catch (SQLException exception) {
                throw new IllegalStateException(exception);
            }
        }
    }
}
