package com.lipms.lipms.iam.validation;
import com.lipms.lipms.iam.enums.UserRole;

import java.util.UUID;

public final class RoleAssignmentValidator {

    private RoleAssignmentValidator() {
    }

    public static void validateRoleAssignment(
            UUID userId,
            UserRole role,
            UUID assignedBy,
            String reason) {

        if (userId == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (role == null) {
            throw new IllegalArgumentException("User role is required");
        }

        if (assignedBy == null) {
            throw new IllegalArgumentException("Assigned by user ID is required");
        }

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Reason is required");
        }

        if (reason.length() > 500) {
            throw new IllegalArgumentException(
                    "Reason cannot exceed 500 characters"
            );
        }
    }

    public static void validateApproval(
            UUID assignedBy,
            UUID approvedBy) {

        if (assignedBy == null || approvedBy == null) {
            throw new IllegalArgumentException(
                    "Assigned by and approved by are required"
            );
        }

        if (assignedBy.equals(approvedBy)) {
            throw new IllegalArgumentException(
                    "A user cannot approve their own role assignment"
            );
        }
    }
}


