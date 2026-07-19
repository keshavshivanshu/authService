package com.keshav.authService.apikey.repository;

import com.keshav.authService.apikey.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApiKeyRepository
        extends JpaRepository<ApiKey, UUID> {

    List<ApiKey> findByUserId(UUID userId);

    List<ApiKey> findByUserIdAndRevokedFalse(UUID userId);

    boolean existsByKeyPrefix(String keyPrefix);
}