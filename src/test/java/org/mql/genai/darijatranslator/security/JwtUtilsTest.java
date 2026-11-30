package org.mql.genai.darijatranslator.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilsTest {

    private JwtUtils jwtUtils;

    @BeforeEach
    void setUp() {
        jwtUtils = new JwtUtils();
        ReflectionTestUtils.setField(jwtUtils, "jwtSecret", "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970");
        ReflectionTestUtils.setField(jwtUtils, "jwtExpirationMs", 3600000L);
    }

    @Test
    void shouldGenerateAndValidateToken() {
        String username = "testuser";
        String token = jwtUtils.generateToken(username);

        assertNotNull(token);
        assertFalse(token.isBlank());
        assertTrue(jwtUtils.validateToken(token));
        assertEquals(username, jwtUtils.extractUsername(token));
    }

    @Test
    void shouldValidateTokenWithUserDetails() {
        UserDetails userDetails = User.builder()
                .username("user1")
                .password("password")
                .authorities(Collections.emptyList())
                .build();

        String token = jwtUtils.generateToken(userDetails);

        assertTrue(jwtUtils.validateToken(token, userDetails));
        assertEquals("user1", jwtUtils.extractUsername(token));
    }

    @Test
    void shouldRejectInvalidToken() {
        assertFalse(jwtUtils.validateToken("invalid.jwt.token"));
    }
}
