package com.keshav.authService.apikey.entity;

import com.keshav.authService.common.entity.AuditableEntity;
import com.keshav.authService.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "api_keys")
public class ApiKey extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "key_prefix", nullable = false, length = 20)
    private String keyPrefix;

    @Column(name = "key_hash", nullable = false, length = 255)
    private String keyHash;

    @Column(name = "last_used_at")
    private Instant lastUsedAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(nullable = false)
    private boolean revoked;

    public static ApiKey create(
            User user,
            String name,
            String keyPrefix,
            String keyHash,
            Instant expiresAt
    ) {
        ApiKey apiKey = new ApiKey();

        apiKey.user = user;
        apiKey.name = name;
        apiKey.keyPrefix = keyPrefix;
        apiKey.keyHash = keyHash;
        apiKey.expiresAt = expiresAt;
        apiKey.revoked = false;

        return apiKey;
    }

    public void revoke() {
        this.revoked = true;
    }

    public void markUsed() {
        this.lastUsedAt = Instant.now();
    }

    public boolean isExpired() {
        return expiresAt != null && expiresAt.isBefore(Instant.now());
    }

    public boolean isActive() {
        return !revoked && !isExpired();
    }
}