package com.lipms.lipms.iam.dto.response;
import com.lipms.lipms.iam.enums.UserRole;
import java.time.OffsetDateTime;
import java.util.UUID;
import com.lipms.lipms.iam.enums.RoleAssignmentStatus;

    public record RoleAssignmentResponseDto(

            UUID id,
            UUID userId,
            UserRole role,
            UUID assignedBy,
            UUID approvedBy,
            OffsetDateTime assignedAt,
            OffsetDateTime revokedAt,
            RoleAssignmentStatus assignmentStatus,
            String reason
    ) {
    }


