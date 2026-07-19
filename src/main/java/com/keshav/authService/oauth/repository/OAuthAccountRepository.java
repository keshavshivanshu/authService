package com.keshav.authService.oauth.repository;

import com.keshav.authService.oauth.entity.OAuthAccount;
import com.keshav.authService.oauth.enums.OAuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OAuthAccountRepository
        extends JpaRepository<OAuthAccount, UUID> {

    Optional<OAuthAccount> findByProviderAndProviderUserId(
            OAuthProvider provider,
            String providerUserId
    );

    Optional<OAuthAccount> findByUserIdAndProvider(
            UUID userId,
            OAuthProvider provider
    );
}