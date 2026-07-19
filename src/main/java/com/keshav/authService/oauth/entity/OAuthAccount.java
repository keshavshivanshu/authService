package com.keshav.authService.oauth.entity;

import com.keshav.authService.common.entity.BaseEntity;
import com.keshav.authService.oauth.enums.OAuthProvider;
import com.keshav.authService.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "oauth_accounts")
public class OAuthAccount extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OAuthProvider provider;

    @Column(name = "provider_user_id", nullable = false, length = 255)
    private String providerUserId;

    @Column(name = "provider_email", length = 255)
    private String providerEmail;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static OAuthAccount create(
            User user,
            OAuthProvider provider,
            String providerUserId,
            String providerEmail
    ) {
        OAuthAccount account = new OAuthAccount();

        account.user = user;
        account.provider = provider;
        account.providerUserId = providerUserId;
        account.providerEmail = providerEmail;
        account.createdAt = Instant.now();

        return account;
    }
}