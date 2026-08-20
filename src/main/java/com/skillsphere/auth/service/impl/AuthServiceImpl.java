package com.skillsphere.auth.service.impl;

import com.skillsphere.auth.dto.LoginRequest;
import com.skillsphere.auth.dto.LoginResponse;
import com.skillsphere.auth.dto.RefreshTokenRequest;
import com.skillsphere.auth.dto.RegisterRequest;
import com.skillsphere.auth.entity.Role;
import com.skillsphere.auth.entity.User;
import com.skillsphere.auth.entity.UserRole;
import com.skillsphere.auth.enums.RoleName;
import com.skillsphere.auth.repository.RoleRepository;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.auth.repository.UserRoleRepository;
import com.skillsphere.auth.service.AuthService;
import com.skillsphere.exception.DuplicateResourceException;
import com.skillsphere.exception.ResourceNotFoundException;
import com.skillsphere.exception.UnauthorizedOperationException;
import com.skillsphere.security.service.JwtTokenProvider;
import com.skillsphere.security.service.UserDetailsServiceImpl;

import com.skillsphere.auth.entity.Student;
import com.skillsphere.auth.entity.Trainer;
import com.skillsphere.auth.repository.StudentRepository;
import com.skillsphere.auth.repository.TrainerRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final StudentRepository studentRepository;
    private final TrainerRepository trainerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsServiceImpl userDetailsService;

    public AuthServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserRoleRepository userRoleRepository,
            StudentRepository studentRepository,
            TrainerRepository trainerRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider,
            UserDetailsServiceImpl userDetailsService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.studentRepository = studentRepository;
        this.trainerRepository = trainerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userDetailsService = userDetailsService;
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

        UserRole userRole = new UserRole();
        userRole.setUser(savedUser);
        userRole.setRole(role);

        userRoleRepository.save(userRole);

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
         * JWT access tokens are stateless.
         *
         * There is no server-side HTTP session to invalidate.
         *
         * Immediate token revocation requires a token blacklist,
         * token-version strategy, or persisted refresh-token model.
         *
         * We will implement the appropriate strategy separately.
         */
    }

    @Override
    public void forgotPassword(
            com.skillsphere.auth.dto.ForgotPasswordRequest request) {

        /*
         * Password-reset token persistence and email delivery
         * will be implemented after introducing the required
         * reset-token persistence model.
         */
    }

    @Override
    public void resetPassword(
            com.skillsphere.auth.dto.ResetPasswordRequest request) {

        /*
         * Password-reset token validation and password update
         * will be implemented together with the reset-token model.
         */
    }
}