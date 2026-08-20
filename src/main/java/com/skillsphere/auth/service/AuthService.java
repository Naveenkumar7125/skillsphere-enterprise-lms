package com.skillsphere.auth.service;

import com.skillsphere.auth.dto.ForgotPasswordRequest;
import com.skillsphere.auth.dto.LoginRequest;
import com.skillsphere.auth.dto.LoginResponse;
import com.skillsphere.auth.dto.RefreshTokenRequest;
import com.skillsphere.auth.dto.RegisterRequest;
import com.skillsphere.auth.dto.ResetPasswordRequest;

public interface AuthService {

    void register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    LoginResponse refreshToken(RefreshTokenRequest request);

    void logout(String accessToken);

    void forgotPassword(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);
}