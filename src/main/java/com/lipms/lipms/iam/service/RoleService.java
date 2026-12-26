package com.lipms.lipms.iam.service;

import com.lipms.lipms.iam.dto.request.RoleAssignmentRequestDto;
import com.lipms.lipms.iam.dto.response.RoleAssignmentResponseDto;
import com.lipms.lipms.iam.enums.UserRole;

import java.util.List;
import java.util.UUID;

public interface RoleService {

    RoleAssignmentResponseDto assignRole(
            UUID userId,
            RoleAssignmentRequestDto request
    );

    void revokeRole(
            UUID assignmentId,
            UUID revokedBy,
            String reason
    );

    List<UserRole> getUserRoles(UUID userId);

}
