package com.healthfromhome.api.service;

import com.healthfromhome.api.entity.User;
import com.healthfromhome.api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;

    }

    public User register(String email, String password, User.Role role) {

        if (repository.existsByEmail(email)) {

            throw new IllegalStateException("User already exists");

        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(role);

        repository.save(user);

        return user;

    }

    public User authenticate(String email, String password) {

        // 1. Load user from DB
        // 2. Verify password hash (BCryptPasswordEncoder)
        // 3. Return user or null
        return new User();

    }

}
