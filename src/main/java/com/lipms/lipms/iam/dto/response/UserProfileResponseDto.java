package com.lipms.lipms.iam.dto.response;
import com.lipms.lipms.iam.enums.VerificationStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

    public record UserProfileResponseDto(

            UUID id,
            UUID userId,
            String firstName,
            String middleName,
            String lastName,
            String phoneNumber,
            String countryCode,
            String stateCode,
            String preferredLanguage,
            String preferredContactMethod,
            VerificationStatus emailVerificationStatus,
            VerificationStatus phoneVerificationStatus,
            UUID partyId,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt

    ) {
    }


