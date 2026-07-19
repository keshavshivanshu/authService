package com.keshav.authService.auth.entity;

import com.keshav.authService.common.entity.AuditableEntity;
import com.keshav.authService.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.net.InetAddress;
import java.time.Instant;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "user_sessions")
public class UserSession extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "refresh_token_hash", nullable = false, length = 255)
    private String refreshTokenHash;

    @Column(name = "device_name", length = 255)
    private String deviceName;

    @Column(length = 100)
    private String browser;

    @Column(name = "operating_system", length = 100)
    private String operatingSystem;

    @Column(name = "ip_address")
    private InetAddress ipAddress;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;

    @Column(name = "last_used_at", nullable = false)
    private Instant lastUsedAt;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(nullable = false)
    private boolean revoked;

    public static UserSession create(
            User user,
            String refreshTokenHash,
            Instant expiresAt,
            String deviceName,
            String browser,
            String operatingSystem,
            InetAddress ipAddress,
            String userAgent
    ) {
        UserSession session = new UserSession();

        session.user = user;
        session.refreshTokenHash = refreshTokenHash;
        session.deviceName = deviceName;
        session.browser = browser;
        session.operatingSystem = operatingSystem;
        session.ipAddress = ipAddress;
        session.userAgent = userAgent;
        session.lastUsedAt = Instant.now();
        session.expiresAt = expiresAt;
        session.revoked = false;

        return session;
    }

    public void revoke() {
        this.revoked = true;
    }

    public void markUsed() {
        this.lastUsedAt = Instant.now();
    }

    public boolean isExpired() {
        return expiresAt.isBefore(Instant.now());
    }

    public boolean isActive() {
        return !revoked && !isExpired();
    }
    void assignTo(User user) {
        this.user = user;
    }
}