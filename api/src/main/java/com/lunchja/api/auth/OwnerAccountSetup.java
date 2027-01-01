package com.lunchja.api.auth;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Creates the owner account from the settings. Also updates the password when the setting changes. */
@Component
public class OwnerAccountSetup implements ApplicationRunner {
    private final UserRepository users;

    private final PasswordEncoder passwordEncoder;

    private final String name;

    private final String email;

    private final String password;

    // @Value reads a setting from application.properties
    OwnerAccountSetup(
        UserRepository users,
        PasswordEncoder passwordEncoder,
        @Value("${owner.name}") String name,
        @Value("${owner.email}") String email,
        @Value("${owner.password}") String password
    ) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.name = name;
        this.email = email.strip().toLowerCase();
        this.password = password;
    }

    // Spring calls this once, right after the app starts
    @Override
    public void run(ApplicationArguments args) {
        Optional<User> owner = users.findByEmail(email);

        if (owner.isEmpty()) {
            users.save(new User(name, email, passwordEncoder.encode(password)));
        }
        else if (!passwordEncoder.matches(password, owner.get().getPasswordHash())) {
            owner.get().setPasswordHash(passwordEncoder.encode(password));
            users.save(owner.get());
        }
    }
}
