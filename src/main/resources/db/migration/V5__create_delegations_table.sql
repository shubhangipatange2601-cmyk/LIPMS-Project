
CREATE TABLE IF NOT EXISTS iam.delegations (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Customer whose account is being represented
    customer_user_id UUID NOT NULL,

    -- Agent or employee receiving delegated access
    delegate_user_id UUID NOT NULL,

    -- Reason for requesting delegated access
    delegation_purpose TEXT NOT NULL,

    -- Operations that the delegate is permitted to perform
    permitted_operations TEXT[] NOT NULL,

    -- Customer consent verification
    consent_verified BOOLEAN NOT NULL DEFAULT FALSE,
    consent_verified_at TIMESTAMPTZ,

    -- Agent assignment verification
    agent_assignment_verified BOOLEAN NOT NULL DEFAULT FALSE,
    agent_assignment_verified_at TIMESTAMPTZ,

    -- Delegation lifecycle
    status VARCHAR(50) NOT NULL,
    valid_from TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMPTZ NOT NULL,
    revoked_at TIMESTAMPTZ,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_delegations_customer
        FOREIGN KEY (customer_user_id)
        REFERENCES iam.users(id),

    CONSTRAINT fk_delegations_delegate
        FOREIGN KEY (delegate_user_id)
        REFERENCES iam.users(id),

    CONSTRAINT chk_delegation_different_users
        CHECK (customer_user_id <> delegate_user_id),

    CONSTRAINT chk_delegation_expiration
        CHECK (expires_at > valid_from),

    CONSTRAINT chk_delegation_operations
        CHECK (
            cardinality(permitted_operations) > 0
            AND NOT (
                permitted_operations &&
                ARRAY[
                    'PASSWORD_RESET',
                    'BANK_ACCOUNT_MODIFICATION',
                    'FINANCIAL_DISBURSEMENT'
                ]::TEXT[]
            )
        )
);

CREATE INDEX IF NOT EXISTS idx_delegations_customer
    ON iam.delegations(customer_user_id);

CREATE INDEX IF NOT EXISTS idx_delegations_delegate
    ON iam.delegations(delegate_user_id);

CREATE INDEX IF NOT EXISTS idx_delegations_status
    ON iam.delegations(status);
