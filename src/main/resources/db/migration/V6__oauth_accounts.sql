CREATE TABLE oauth_accounts
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL,

    provider VARCHAR(30) NOT NULL,

    provider_user_id VARCHAR(255) NOT NULL,

    provider_email VARCHAR(255),

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_oauth_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_provider_account
        UNIQUE(provider, provider_user_id)
);

CREATE INDEX idx_oauth_user
ON oauth_accounts(user_id);

CREATE INDEX idx_oauth_provider
ON oauth_accounts(provider);