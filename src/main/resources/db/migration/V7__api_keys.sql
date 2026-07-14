CREATE TABLE api_keys
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL,

    name VARCHAR(100) NOT NULL,

    key_prefix VARCHAR(20) NOT NULL,

    key_hash VARCHAR(255) NOT NULL,

    last_used_at TIMESTAMPTZ,

    expires_at TIMESTAMPTZ,

    revoked BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_api_keys_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_api_keys_user
ON api_keys(user_id);

CREATE INDEX idx_api_keys_prefix
ON api_keys(key_prefix);

CREATE INDEX idx_api_keys_revoked
ON api_keys(revoked);