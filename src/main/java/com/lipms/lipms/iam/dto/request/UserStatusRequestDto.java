package com.lipms.lipms.iam.dto.request;
import com.lipms.lipms.iam.enums.UserStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserStatusRequestDto(

        @NotNull(message = "User status is required")
        UserStatus status,

        @NotBlank(message = "Reason is required")
        @Size(max = 500, message = "Reason cannot exceed 500 characters")
        String reason

)
{
}


