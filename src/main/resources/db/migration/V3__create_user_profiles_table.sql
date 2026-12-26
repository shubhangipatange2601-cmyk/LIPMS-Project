
CREATE TABLE IF NOT EXISTS iam.user_profiles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL UNIQUE,

    first_name VARCHAR(100),
    middle_name VARCHAR(100),
    last_name VARCHAR(100),

    phone_number VARCHAR(20),
    country_code VARCHAR(10),
    state_code VARCHAR(20),

    preferred_language VARCHAR(20),
    preferred_contact_method VARCHAR(50),

    email_verification_status VARCHAR(50),
    phone_verification_status VARCHAR(50),

    party_id UUID,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_profiles_user
        FOREIGN KEY (user_id)
        REFERENCES iam.users(id)
);
