CREATE TABLE IF NOT EXISTS iam.users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    keycloak_user_id VARCHAR(255) NOT NULL,
    identity_issuer VARCHAR(500) NOT NULL,

    email VARCHAR(320),
    user_type VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    tenant_id UUID,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    created_by UUID,
    updated_by UUID,

    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT uk_users_identity
        UNIQUE (identity_issuer, keycloak_user_id)
);