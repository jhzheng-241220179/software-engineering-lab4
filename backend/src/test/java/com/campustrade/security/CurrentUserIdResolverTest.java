package com.campustrade.security;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CurrentUserIdResolverTest {

    @Test
    void missingDatabaseUserIsRejectedWithoutIndexAccess() {
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        Authentication authentication = mock(Authentication.class);

        when(authentication.isAuthenticated()).thenReturn(true);
        when(authentication.getName()).thenReturn("missing@example.com");

        when(jdbcTemplate.query(
                anyString(),
                org.mockito.ArgumentMatchers.<RowMapper<Long>>any(),
                anyString()
        )).thenReturn(List.of());

        CurrentUserIdResolver resolver =
                new CurrentUserIdResolver(jdbcTemplate);

        assertThrows(
                AccessDeniedException.class,
                () -> resolver.requireCurrentUserId(authentication)
        );
    }
}
