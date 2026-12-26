package com.lipms.lipms.iam.event;
import java.time.Instant;
import java.util.UUID;

public record UserRoleChangedEvent(
        UUID userId,
        String email,
        String oldRole,
        String newRole,
        Instant occurredAt
) {
}
