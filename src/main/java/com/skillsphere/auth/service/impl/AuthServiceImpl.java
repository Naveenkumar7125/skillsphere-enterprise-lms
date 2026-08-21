package com.skillsphere.auth.service.impl;

import com.skillsphere.auth.dto.ForgotPasswordRequest;
import com.skillsphere.auth.dto.LoginRequest;
import com.skillsphere.auth.dto.LoginResponse;
import com.skillsphere.auth.dto.RefreshTokenRequest;
import com.skillsphere.auth.dto.RegisterRequest;
import com.skillsphere.auth.dto.ResetPasswordRequest;

import com.skillsphere.auth.entity.PasswordResetToken;
import com.skillsphere.auth.entity.Role;
import com.skillsphere.auth.entity.Student;
import com.skillsphere.auth.entity.Trainer;
import com.skillsphere.auth.entity.User;
import com.skillsphere.auth.entity.UserRole;

import com.skillsphere.auth.enums.RoleName;

import com.skillsphere.auth.repository.PasswordResetTokenRepository;
import com.skillsphere.auth.repository.RoleRepository;
import com.skillsphere.auth.repository.StudentRepository;
import com.skillsphere.auth.repository.TrainerRepository;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.auth.repository.UserRoleRepository;

import com.skillsphere.auth.service.AuthService;

import com.skillsphere.exception.DuplicateResourceException;
import com.skillsphere.exception.InvalidOperationException;
import com.skillsphere.exception.ResourceNotFoundException;
import com.skillsphere.exception.UnauthorizedOperationException;

import com.skillsphere.security.service.JwtTokenProvider;
import com.skillsphere.security.service.UserDetailsServiceImpl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    private final StudentRepository studentRepository;
    private final TrainerRepository trainerRepository;

    private final PasswordResetTokenRepository passwordResetTokenRepository;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsServiceImpl userDetailsService;

    private final SecureRandom secureRandom;
    private final long passwordResetExpiration;

    public AuthServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserRoleRepository userRoleRepository,
            StudentRepository studentRepository,
            TrainerRepository trainerRepository,
            PasswordResetTokenRepository passwordResetTokenRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider,
            UserDetailsServiceImpl userDetailsService,
            @Value("${app.auth.password-reset-expiration}")
            long passwordResetExpiration) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.studentRepository = studentRepository;
        this.trainerRepository = trainerRepository;
        this.passwordResetTokenRepository = passwordResetTokenRepository;

        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userDetailsService = userDetailsService;

        this.secureRandom = new SecureRandom();
        this.passwordResetExpiration = passwordResetExpiration;
    }

    @Override
    public void register(RegisterRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateResourceException(
                    "A user with this email already exists"
            );
        }

        /*
         * Public registration is restricted to STUDENT.
         * ADMIN/TRAINER/HR/EVALUATOR accounts should be
         * created through controlled administrative operations.
         */
        RoleName requestedRole = request.getRole();

        if (requestedRole != RoleName.STUDENT) {
            throw new UnauthorizedOperationException(
                    "Public registration is only available for STUDENT accounts"
            );
        }

        Role role = roleRepository.findByName(requestedRole)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found: " + requestedRole
                        )
                );

        User user = new User();

        user.setFirstName(
                request.getFirstName().trim()
        );

        user.setLastName(
                request.getLastName().trim()
        );

        user.setEmail(email);

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setPhone(
                request.getPhone() == null
                        ? null
                        : request.getPhone().trim()
        );

        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        /*
         * Create USER_ROLE relationship.
         */
        UserRole userRole = new UserRole();
        userRole.setUser(savedUser);
        userRole.setRole(role);

        userRoleRepository.save(userRole);

        /*
         * Create the appropriate profile entity.
         */
        if (requestedRole == RoleName.STUDENT) {

            Student student = new Student();
            student.setUser(savedUser);

            studentRepository.save(student);

        } else if (requestedRole == RoleName.TRAINER) {

            Trainer trainer = new Trainer();
            trainer.setUser(savedUser);

            trainerRepository.save(trainer);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase();

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            request.getPassword()
                    )
            );

        } catch (BadCredentialsException exception) {

            throw new BadCredentialsException(
                    "Invalid email or password"
            );
        }

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid email or password"
                        )
                );

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new UnauthorizedOperationException(
                    "User account is inactive"
            );
        }

        String accessToken =
                jwtTokenProvider.generateAccessToken(email);

        String refreshToken =
                jwtTokenProvider.generateRefreshToken(email);

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(email);

        LoginResponse response = new LoginResponse();

        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);
        response.setTokenType("Bearer");

        response.setExpiresIn(
                jwtTokenProvider.getAccessTokenExpiration() / 1000
        );

        response.setUser(
                UserResponseMapper.toResponse(
                        user,
                        userDetails
                )
        );

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse refreshToken(
            RefreshTokenRequest request) {

        String refreshToken = request.getRefreshToken();

        if (!jwtTokenProvider.isRefreshToken(refreshToken)) {
            throw new UnauthorizedOperationException(
                    "Invalid refresh token"
            );
        }

        if (!jwtTokenProvider.isTokenValid(refreshToken)) {
            throw new UnauthorizedOperationException(
                    "Refresh token is expired or invalid"
            );
        }

        String email =
                jwtTokenProvider.extractUsername(refreshToken);

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new UnauthorizedOperationException(
                    "User account is inactive"
            );
        }

        String newAccessToken =
                jwtTokenProvider.generateAccessToken(email);

        String newRefreshToken =
                jwtTokenProvider.generateRefreshToken(email);

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(email);

        LoginResponse response = new LoginResponse();

        response.setAccessToken(newAccessToken);
        response.setRefreshToken(newRefreshToken);
        response.setTokenType("Bearer");

        response.setExpiresIn(
                jwtTokenProvider.getAccessTokenExpiration() / 1000
        );

        response.setUser(
                UserResponseMapper.toResponse(
                        user,
                        userDetails
                )
        );

        return response;
    }

    @Override
    public void logout(String accessToken) {

        /*
         * Current implementation uses stateless JWT authentication.
         *
         * There is no server-side HTTP session to invalidate.
         *
         * The access token remains cryptographically valid until
         * it expires.
         *
         * Immediate token revocation can be added later using a
         * token blacklist/revocation mechanism if required.
         */
    }

    @Override
    public void forgotPassword(
            ForgotPasswordRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase();

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email
                        )
                );

        /*
         * Invalidate all previously unused reset tokens
         * belonging to this user.
         */
        List<PasswordResetToken> previousTokens =
                passwordResetTokenRepository
                        .findAllByUserIdAndUsedFalse(user.getId());

        for (PasswordResetToken previousToken : previousTokens) {
            previousToken.setUsed(true);
        }

        if (!previousTokens.isEmpty()) {
            passwordResetTokenRepository.saveAll(previousTokens);
        }

        /*
         * Generate a cryptographically secure reset token.
         */
        String token = generateResetToken();

        PasswordResetToken resetToken =
                new PasswordResetToken();

        resetToken.setToken(token);
        resetToken.setUser(user);

        resetToken.setExpiresAt(
                LocalDateTime.now()
                        .plusSeconds(passwordResetExpiration / 1000)
        );

        resetToken.setUsed(false);

        passwordResetTokenRepository.save(resetToken);

        /*
         * Temporary local-development behavior.
         *
         * Later this token should be sent through Spring Mail
         * rather than printed to the console.
         *
         * Never expose reset tokens through logs in production.
         */
        System.out.println(
                "Password reset token for "
                        + email
                        + ": "
                        + token
        );
    }

    @Override
    public void resetPassword(
            ResetPasswordRequest request) {

        String token = request.getToken()
                .trim();

        PasswordResetToken resetToken =
                passwordResetTokenRepository
                        .findByToken(token)
                        .orElseThrow(() ->
                                new InvalidOperationException(
                                        "Invalid password reset token"
                                )
                        );

        if (resetToken.isUsed()) {
            throw new InvalidOperationException(
                    "Password reset token has already been used"
            );
        }

        if (resetToken.getExpiresAt()
                .isBefore(LocalDateTime.now())) {

            throw new InvalidOperationException(
                    "Password reset token has expired"
            );
        }

        User user = resetToken.getUser();

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new InvalidOperationException(
                    "User account is inactive"
            );
        }

        /*
         * Change password only after the token has passed
         * all validation checks.
         */
        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );

        userRepository.save(user);

        /*
         * Make the reset token single-use.
         */
        resetToken.setUsed(true);

        passwordResetTokenRepository.save(resetToken);
    }

    private String generateResetToken() {

        byte[] bytes = new byte[32];

        secureRandom.nextBytes(bytes);

        StringBuilder token = new StringBuilder(64);

        for (byte value : bytes) {
            token.append(
                    String.format("%02x", value)
            );
        }

        return token.toString();
    }
}