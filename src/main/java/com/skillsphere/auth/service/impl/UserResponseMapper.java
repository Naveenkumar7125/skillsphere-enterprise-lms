package com.skillsphere.auth.service.impl;

import com.skillsphere.auth.dto.UserResponse;
import com.skillsphere.auth.entity.User;
import com.skillsphere.auth.entity.UserRole;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public final class UserResponseMapper {

    private UserResponseMapper() {
    }

    public static UserResponse toResponse(
            User user,
            UserDetails userDetails) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setEnabled(user.getEnabled());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());

        List<com.skillsphere.auth.enums.RoleName> roles =
                userDetails.getAuthorities()
                        .stream()
                        .map(authority ->
                                authority.getAuthority()
                        )
                        .filter(authority ->
                                authority.startsWith("ROLE_")
                        )
                        .map(authority ->
                                authority.substring(5)
                        )
                        .map(com.skillsphere.auth.enums.RoleName::valueOf)
                        .toList();

        response.setRoles(roles);

        return response;
    }

    public static UserResponse toResponse(
            User user,
            List<UserRole> userRoles) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setEnabled(user.getEnabled());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());

        response.setRoles(
                userRoles.stream()
                        .map(UserRole::getRole)
                        .map(role -> role.getName())
                        .toList()
        );

        return response;
    }
}