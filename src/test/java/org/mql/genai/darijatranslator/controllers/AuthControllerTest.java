package org.mql.genai.darijatranslator.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mql.genai.darijatranslator.models.AuthRequestModel;
import org.mql.genai.darijatranslator.models.AuthResponseModel;
import org.mql.genai.darijatranslator.models.RegisterRequestModel;
import org.mql.genai.darijatranslator.models.ResponseModel;
import org.mql.genai.darijatranslator.models.UserEntity;
import org.mql.genai.darijatranslator.repositories.UserRepository;
import org.mql.genai.darijatranslator.security.CustomUserDetailsService;
import org.mql.genai.darijatranslator.security.JwtUtils;
import org.mql.genai.darijatranslator.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class AuthControllerTest {

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private UserRepository userRepository;
    private CustomUserDetailsService userDetailsService;
    private final JwtUtils jwtUtils = new JwtUtils();
    private AuthController controller;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(jwtUtils, "jwtSecret", "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970");
        ReflectionTestUtils.setField(jwtUtils, "jwtExpirationMs", 3600000L);

        userRepository = Mockito.mock(UserRepository.class);
        userDetailsService = new CustomUserDetailsService(userRepository);

        UserEntity adminEntity = new UserEntity("admin", passwordEncoder.encode("password123"), "ROLE_ADMIN");
        when(userRepository.findByUsername(eq("admin"))).thenReturn(Optional.of(adminEntity));

        org.springframework.security.authentication.AuthenticationManager authManager = authentication -> {
            String username = authentication.getName();
            String password = authentication.getCredentials().toString();
            var user = userDetailsService.loadUserByUsername(username);
            if (!passwordEncoder.matches(password, user.getPassword())) {
                throw new BadCredentialsException("Invalid password");
            }
            return new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(user, password, user.getAuthorities());
        };

        AuthService authService = new AuthService(authManager, userRepository, passwordEncoder, jwtUtils);
        controller = new AuthController(authService);
    }

    @Test
    void shouldLoginDefaultUserSuccessfully() {
        AuthRequestModel request = new AuthRequestModel("admin", "password123");

        ResponseEntity<ResponseModel<AuthResponseModel>> response = controller.login(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isSuccess());
        assertNotNull(response.getBody().getData().getToken());
        assertEquals("admin", response.getBody().getData().getUsername());
    }

    @Test
    void shouldFailLoginWithWrongPassword() {
        AuthRequestModel request = new AuthRequestModel("admin", "wrongpassword");

        ResponseEntity<ResponseModel<AuthResponseModel>> response = controller.login(request);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
    }

    @Test
    void shouldRegisterNewUserAndGenerateToken() {
        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(userRepository.save(any(UserEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        RegisterRequestModel request = new RegisterRequestModel("newuser", "newpass123", "USER");

        ResponseEntity<ResponseModel<AuthResponseModel>> response = controller.register(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isSuccess());
        assertEquals("newuser", response.getBody().getData().getUsername());
        assertNotNull(response.getBody().getData().getToken());
    }
}
