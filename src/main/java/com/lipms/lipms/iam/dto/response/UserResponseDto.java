package com.lipms.lipms.iam.dto.response;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.enums.UserStatus;
import com.lipms.lipms.iam.enums.UserType;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

    public record UserResponseDto(

            UUID userId,
            String firstName,
            String lastName,
            String email,
            UserType userType,
            Set<UserRole> roles,
            UserStatus status,
            boolean emailVerified,
            OffsetDateTime createdAt

    ) {
    }


