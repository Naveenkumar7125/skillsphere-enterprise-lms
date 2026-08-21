package com.skillsphere.auth.repository;

import com.skillsphere.auth.entity.PasswordResetToken;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PasswordResetTokenRepository
        extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByToken(String token);

    List<PasswordResetToken> findAllByUserIdAndUsedFalse(Long userId);
}