
CREATE TABLE IF NOT EXISTS iam.role_assignments (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL,

    role VARCHAR(50) NOT NULL,

    assigned_by UUID,

    approved_by UUID,

    assigned_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    revoked_at TIMESTAMPTZ,

    assignment_status VARCHAR(50) NOT NULL,

    reason TEXT,

    CONSTRAINT fk_role_assignments_user
        FOREIGN KEY (user_id)
        REFERENCES iam.users(id)
);
