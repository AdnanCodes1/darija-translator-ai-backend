package org.mql.genai.darijatranslator.services;

import org.mql.genai.darijatranslator.models.AuthRequestModel;
import org.mql.genai.darijatranslator.models.AuthResponseModel;
import org.mql.genai.darijatranslator.models.RegisterRequestModel;
import org.mql.genai.darijatranslator.models.UserEntity;
import org.mql.genai.darijatranslator.repositories.UserRepository;
import org.mql.genai.darijatranslator.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public AuthResponseModel login(AuthRequestModel request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtils.generateToken(userDetails);

        return new AuthResponseModel(token, userDetails.getUsername(), jwtUtils.getJwtExpirationMs());
    }

    @Transactional
    public AuthResponseModel register(RegisterRequestModel request) {
        String username = request.getUsername() != null ? request.getUsername().trim().toLowerCase() : "";
        if (username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username '" + request.getUsername() + "' is already taken");
        }

        String rawRole = request.getRole();
        String role = (rawRole != null && !rawRole.isBlank()) ? rawRole.toUpperCase() : "ROLE_USER";
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        UserEntity newUser = new UserEntity(
                username,
                passwordEncoder.encode(request.getPassword()),
                role
        );
        userRepository.save(newUser);

        String token = jwtUtils.generateToken(username);
        return new AuthResponseModel(token, username, jwtUtils.getJwtExpirationMs());
    }
}
