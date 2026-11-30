package org.mql.genai.darijatranslator.config;

import org.mql.genai.darijatranslator.models.UserEntity;
import org.mql.genai.darijatranslator.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUserIfNotExists("admin", "password123", "ROLE_ADMIN");
        seedUserIfNotExists("user", "password123", "ROLE_USER");
    }

    private void seedUserIfNotExists(String username, String rawPassword, String role) {
        if (!userRepository.existsByUsername(username)) {
            UserEntity user = new UserEntity(
                    username,
                    passwordEncoder.encode(rawPassword),
                    role
            );
            userRepository.save(user);
            logger.info("Seeded default user: '{}' with role: '{}'", username, role);
        }
    }
}
