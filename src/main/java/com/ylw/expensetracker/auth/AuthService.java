package com.ylw.expensetracker.auth;

import com.ylw.expensetracker.auth.dto.AuthResponse;
import com.ylw.expensetracker.auth.dto.LoginRequest;
import com.ylw.expensetracker.auth.dto.RegisterRequest;
import com.ylw.expensetracker.common.config.JwtUtil;
import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        log.info("Registering user with email : {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(
                    ErrorCode.USER_ALREADY_EXISTS, request.getEmail()
            );
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
        log.info("User registered successfully — id : {}", user.getId());

        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        log.info("Login attempt for email : {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.INVALID_CREDENTIALS
                ));

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.INVALID_CREDENTIALS);
        }

        log.info("Login successful — user id : {}", user.getId());
        return buildAuthResponse(user);
    }

    public void logout(Long userId) {
        log.info("Logout user id : {}", userId);
        // future improvement:
        // → Redis blacklist
        // → token versioning
        // → refresh token pattern
    }

    private AuthResponse buildAuthResponse(User user) {
        return AuthResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .token(jwtUtil.generateToken(user.getId()))
                .expiresAt(Instant.now().plusMillis(jwtUtil.getExpiration()))
                .build();
    }
}