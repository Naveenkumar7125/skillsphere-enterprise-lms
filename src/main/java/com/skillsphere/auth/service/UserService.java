package com.skillsphere.auth.service;

import com.skillsphere.auth.dto.ChangePasswordRequest;
import com.skillsphere.auth.dto.CreateUserRequest;
import com.skillsphere.auth.dto.UpdateUserRequest;
import com.skillsphere.auth.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse getCurrentUser(String email);

    UserResponse updateCurrentUser(
            String email,
            UpdateUserRequest request
    );

    void changePassword(
            String email,
            ChangePasswordRequest request
    );

    UserResponse createUser(
            CreateUserRequest request
    );

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long userId);

    void activateUser(Long userId);

    void deactivateUser(Long userId);
}