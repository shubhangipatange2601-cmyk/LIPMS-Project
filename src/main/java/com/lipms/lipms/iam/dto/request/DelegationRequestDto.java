package com.lipms.lipms.iam.dto.request;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

    public record DelegationRequestDto(

            @NotNull(message = "Customer user ID is required")
            UUID customerUserId,

            @NotNull(message = "Delegate user ID is required")
            UUID delegateUserId,

            @NotBlank(message = "Purpose is required")
            @Size(max = 500, message = "Purpose cannot exceed 500 characters")
            String purpose,

            @NotEmpty(message = "At least one permitted operation is required")
            Set<@NotBlank String> permittedOperations,

            @NotNull(message = "Expiration date is required")
            @Future(message = "Expiration date must be in the future")
            OffsetDateTime expiresAt

    ) {
    }


