package com.keshav.authService.auth.repository;

import com.keshav.authService.auth.entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserSessionRepository
        extends JpaRepository<UserSession, UUID> {

    List<UserSession> findByUserId(UUID userId);

    List<UserSession> findByUserIdAndRevokedFalse(UUID userId);
}