
CREATE TABLE IF NOT EXISTS audit.security_events (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    actor_id UUID,
    subject_id UUID,

    event_type VARCHAR(100) NOT NULL,

    resource_type VARCHAR(100),
    resource_id VARCHAR(255),

    outcome VARCHAR(50) NOT NULL,

    ip_address VARCHAR(45),

    correlation_id VARCHAR(255),

    reason TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_security_events_actor
    ON audit.security_events(actor_id);

CREATE INDEX IF NOT EXISTS idx_security_events_subject
    ON audit.security_events(subject_id);

CREATE INDEX IF NOT EXISTS idx_security_events_event_type
    ON audit.security_events(event_type);

CREATE INDEX IF NOT EXISTS idx_security_events_created_at
    ON audit.security_events(created_at);
