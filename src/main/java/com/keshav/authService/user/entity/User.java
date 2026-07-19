package com.keshav.authService.user.entity;

import com.keshav.authService.apikey.entity.ApiKey;
import com.keshav.authService.auth.entity.UserSession;
import com.keshav.authService.common.entity.AuditableEntity;
import com.keshav.authService.common.enums.UserStatus;
import com.keshav.authService.oauth.entity.OAuthAccount;
import com.keshav.authService.rbac.entity.UserRole;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "users"
)
public class User extends AuditableEntity {

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private UserStatus status;

    @Column(name = "email_verified", nullable = false)
    private boolean emailVerified;

    @Column(name = "last_login_at")
    private Instant lastLoginAt;

    @Column(name = "failed_login_attempts", nullable = false)
    private int failedLoginAttempts;

    @Column(name = "account_locked_until")
    private Instant accountLockedUntil;

    @Column(name = "password_changed_at")
    private Instant passwordChangedAt;

    @Version
    private Long version;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private final Set<UserRole> userRoles = new HashSet<>();
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private final Set<UserSession> sessions = new HashSet<>();
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private final Set<OAuthAccount> oauthAccounts = new HashSet<>();
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private final Set<ApiKey> apiKeys = new HashSet<>();
    public void verifyEmail() {
        this.emailVerified = true;
    }
    public void recordSuccessfulLogin(Instant loginTime) {
        this.lastLoginAt = loginTime;
        this.failedLoginAttempts = 0;
        this.accountLockedUntil = null;
    }
    public void incrementFailedLoginAttempts() {
        this.failedLoginAttempts++;
    }
    public void resetFailedLoginAttempts() {
        this.failedLoginAttempts = 0;
    }
    public void lockUntil(Instant lockedUntil) {
        this.status = UserStatus.LOCKED;
        this.accountLockedUntil = lockedUntil;
    }
    public void unlock() {
        this.status = UserStatus.ACTIVE;
        this.accountLockedUntil = null;
        this.failedLoginAttempts = 0;
    }
    public boolean isLocked() {
        return status == UserStatus.LOCKED
                && accountLockedUntil != null
                && accountLockedUntil.isAfter(Instant.now());
    }
    public void changePassword(String passwordHash) {
        this.passwordHash = passwordHash;
        this.passwordChangedAt = Instant.now();
    }
    public void addSession(UserSession session) {
        sessions.add(session);
    }

    public void removeSession(UserSession session) {
        sessions.remove(session);
    }

    public void addApiKey(ApiKey apiKey) {
        apiKeys.add(apiKey);
    }

    public void removeApiKey(ApiKey apiKey) {
        apiKeys.remove(apiKey);
    }

    public void addOAuthAccount(OAuthAccount account) {
        oauthAccounts.add(account);
    }

    public static User create(
            String email,
            String passwordHash,
            String firstName,
            String lastName
    ) {
        User user = new User();

        user.email = email;
        user.passwordHash = passwordHash;
        user.firstName = firstName;
        user.lastName = lastName;

        user.status = UserStatus.PENDING_VERIFICATION;
        user.emailVerified = false;
        user.failedLoginAttempts = 0;

        return user;
    }
    public String getFullName() {
        return String.format("%s %s", firstName, lastName);
    }
}