package com.keshav.authService.auth.service;

import com.keshav.authService.auth.dto.LoginRequest;
import com.keshav.authService.auth.dto.LoginResponse;
import com.keshav.authService.auth.dto.SignupRequest;
import com.keshav.authService.auth.dto.SignupResponse;
import com.keshav.authService.auth.mapper.AuthMapper;
import com.keshav.authService.common.exception.DuplicateResourceException;
import com.keshav.authService.common.exception.InvalidCredentialsException;
import com.keshav.authService.user.entity.User;
import com.keshav.authService.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthMapper authMapper;

    @Override
    public SignupResponse signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                    "Email already registered."
            );
        }

        String encodedPassword = passwordEncoder.encode(request.password());

        User user = User.create(
                request.email(),
                encodedPassword,
                request.firstName(),
                request.lastName()
        );

        User savedUser = userRepository.save(user);

        return authMapper.toSignupResponse(savedUser);
    }
    @Override
    @Transactional(readOnly = false)
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            user.incrementFailedLoginAttempts();
            throw new InvalidCredentialsException();
        }

        user.recordSuccessfulLogin(Instant.now());

        return new LoginResponse(
                "",
                "",
                "Bearer",
                0
        );
    }
}