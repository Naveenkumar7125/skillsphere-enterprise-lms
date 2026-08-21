package com.example.service;

import com.example.dto.RegisterRequest;
import com.example.entity.User;
import com.example.enums.Role;
import com.example.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // FIND USER BY USERNAME
    // =========================

    public User findByUsername(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found: " + username
                        )
                );
    }

    // =========================
    // STUDENT REGISTRATION
    // =========================

    public User registerStudent(RegisterRequest request) {

        if (request.getUsername() == null ||
            request.getUsername().trim().isEmpty()) {

            throw new RuntimeException(
                    "Username is required"
            );
        }

        if (request.getPassword() == null ||
            request.getPassword().trim().isEmpty()) {

            throw new RuntimeException(
                    "Password is required"
            );
        }

        if (userRepository
                .findByUsername(request.getUsername())
                .isPresent()) {

            throw new RuntimeException(
                    "Username already exists"
            );
        }

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        // Student registers themselves
        user.setRole(Role.STUDENT);

        return userRepository.save(user);
    }

    // =========================
    // ADMIN CREATES TRAINER
    // =========================

    public User createTrainer(RegisterRequest request) {

        if (request.getUsername() == null ||
            request.getUsername().trim().isEmpty()) {

            throw new RuntimeException(
                    "Username is required"
            );
        }

        if (request.getPassword() == null ||
            request.getPassword().trim().isEmpty()) {

            throw new RuntimeException(
                    "Password is required"
            );
        }

        if (userRepository
                .findByUsername(request.getUsername())
                .isPresent()) {

            throw new RuntimeException(
                    "Username already exists"
            );
        }

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        // Trainer is created by Admin
        user.setRole(Role.TRAINER);

        return userRepository.save(user);
    }
}