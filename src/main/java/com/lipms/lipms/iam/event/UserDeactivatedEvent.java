package com.lipms.lipms.iam.event;
import java.time.Instant;
import java.util.UUID;

public record UserDeactivatedEvent(
        UUID userId,
        String email,
        String reason,
        Instant occurredAt
) {
}
