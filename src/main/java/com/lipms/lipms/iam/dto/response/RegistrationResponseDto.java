package com.lipms.lipms.iam.dto.response;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.enums.UserStatus;

import java.util.UUID;

public record RegistrationResponseDto(

        UUID userId,
        String email,
        UserRole role,
        UserStatus status

) {
}


