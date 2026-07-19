package com.keshav.authService.auth.dto;

import java.time.Instant;
import java.util.UUID;

public record SignupResponse(

        UUID userId,

        String email,

        String fullName,

        Instant createdAt,

        boolean emailVerificationRequired

) {
}