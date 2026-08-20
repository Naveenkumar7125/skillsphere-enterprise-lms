package com.skillsphere.auth.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.skillsphere.auth.dto.ChangePasswordRequest;
import com.skillsphere.auth.dto.UpdateUserRequest;
import com.skillsphere.auth.dto.UserResponse;
import com.skillsphere.auth.entity.User;
import com.skillsphere.auth.entity.UserRole;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.auth.repository.UserRoleRepository;
import com.skillsphere.auth.service.UserService;
import com.skillsphere.exception.DuplicateResourceException;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            UserRoleRepository userRoleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String email) {

        User user = findUserByEmail(email);

        List<UserRole> userRoles =
                userRoleRepository.findAllByUserId(user.getId());

        return UserResponseMapper.toResponse(
                user,
                userRoles
        );
    }

    @Override
    public UserResponse updateCurrentUser(
            String email,
            UpdateUserRequest request) {

        User user = findUserByEmail(email);

        String newEmail = request.getEmail()
                .trim()
                .toLowerCase();

        if (!user.getEmail().equalsIgnoreCase(newEmail)
                && userRepository.existsByEmailIgnoreCase(newEmail)) {

            throw new DuplicateResourceException(
                    "A user with this email already exists"
            );
        }

        user.setFirstName(
                request.getFirstName().trim()
        );

        user.setLastName(
                request.getLastName().trim()
        );

        user.setEmail(newEmail);

        user.setPhone(
                request.getPhone() == null
                        ? null
                        : request.getPhone().trim()
        );

        User savedUser = userRepository.save(user);

        List<UserRole> userRoles =
                userRoleRepository.findAllByUserId(savedUser.getId());

        return UserResponseMapper.toResponse(
                savedUser,
                userRoles
        );
    }

    @Override
    public void changePassword(
            String email,
            ChangePasswordRequest request) {

        User user = findUserByEmail(email);

        boolean currentPasswordMatches =
                passwordEncoder.matches(
                        request.getCurrentPassword(),
                        user.getPassword()
                );

        if (!currentPasswordMatches) {

            throw new InvalidOperationException(
                    "Current password is incorrect"
            );
        }

        boolean samePassword =
                passwordEncoder.matches(
                        request.getNewPassword(),
                        user.getPassword()
                );

        if (samePassword) {

            throw new InvalidOperationException(
                    "New password must be different from the current password"
            );
        }

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );

        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> {

                    List<UserRole> userRoles =
                            userRoleRepository.findAllByUserId(
                                    user.getId()
                            );

                    return UserResponseMapper.toResponse(
                            user,
                            userRoles
                    );
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {

        User user = findUserById(userId);

        List<UserRole> userRoles =
                userRoleRepository.findAllByUserId(user.getId());

        return UserResponseMapper.toResponse(
                user,
                userRoles
        );
    }

    @Override
    public void activateUser(Long userId) {

        User user = findUserById(userId);

        if (Boolean.TRUE.equals(user.getEnabled())) {

            throw new InvalidOperationException(
                    "User account is already active"
            );
        }

        user.setEnabled(true);

        userRepository.save(user);
    }

    @Override
    public void deactivateUser(Long userId) {

        User user = findUserById(userId);

        if (!Boolean.TRUE.equals(user.getEnabled())) {

            throw new InvalidOperationException(
                    "User account is already inactive"
            );
        }

        user.setEnabled(false);

        userRepository.save(user);
    }

    private User findUserByEmail(String email) {

        return userRepository.findByEmailIgnoreCase(
                email.trim().toLowerCase()
        ).orElseThrow(() ->
                new ResourceNotFoundException(
                        "User not found with email: " + email
                )
        );
    }

    private User findUserById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );
    }
}