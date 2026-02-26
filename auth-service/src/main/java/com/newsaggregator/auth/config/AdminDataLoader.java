package com.newsaggregator.auth.config;

import com.newsaggregator.auth.model.User;
import com.newsaggregator.auth.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Creates a default admin account on startup if it does not exist.
 * Use these credentials to test the application.
 */
@Component
public class AdminDataLoader implements ApplicationRunner {

    private static final String ADMIN_EMAIL = "admin@newsaggregator.com";
    private static final String ADMIN_PASSWORD = "Admin@123";
    private static final String ADMIN_NAME = "Admin";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.findByEmail(ADMIN_EMAIL).isEmpty()) {
            User admin = new User();
            admin.setName(ADMIN_NAME);
            admin.setEmail(ADMIN_EMAIL);
            admin.setPassword(passwordEncoder.encode(ADMIN_PASSWORD));
            admin.setRole(User.Role.ADMIN);
            admin.setEmailVerified(true); // No email verification needed for seed admin
            userRepository.save(admin);
            System.out.println(">>> Default admin account created: " + ADMIN_EMAIL + " / " + ADMIN_PASSWORD);
        }
    }
}
