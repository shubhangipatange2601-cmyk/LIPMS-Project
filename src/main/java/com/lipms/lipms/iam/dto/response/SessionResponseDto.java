package com.lipms.lipms.iam.dto.response;
import java.time.OffsetDateTime;
import java.util.UUID;

    public record SessionResponseDto(

            UUID sessionId,
            UUID userId,
            OffsetDateTime issuedAt,
            OffsetDateTime expiresAt,
            String status

    ) {
    }


