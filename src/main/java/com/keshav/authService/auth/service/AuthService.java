package com.keshav.authService.auth.service;

import com.keshav.authService.auth.dto.LoginRequest;
import com.keshav.authService.auth.dto.LoginResponse;
import com.keshav.authService.auth.dto.SignupRequest;
import com.keshav.authService.auth.dto.SignupResponse;

public interface AuthService {

    SignupResponse signup(SignupRequest request);
    LoginResponse login(LoginRequest request);
}