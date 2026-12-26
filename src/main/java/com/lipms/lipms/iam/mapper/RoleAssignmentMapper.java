package com.lipms.lipms.iam.mapper;
import com.lipms.lipms.iam.entity.RoleAssignment;
import com.lipms.lipms.iam.dto.response.RoleAssignmentResponseDto;

public class RoleAssignmentMapper {

    public RoleAssignmentResponseDto toRoleAssignmentResponseDto(
            RoleAssignment roleAssignment) {

        if (roleAssignment == null) {
            return null;
        }

        return new RoleAssignmentResponseDto(
                roleAssignment.getId(),
                roleAssignment.getUserId(),
                roleAssignment.getRole(),
                roleAssignment.getAssignedBy(),
                roleAssignment.getApprovedBy(),
                roleAssignment.getAssignedAt(),
                roleAssignment.getRevokedAt(),
                roleAssignment.getAssignmentStatus(),
                roleAssignment.getReason()
        );
    }
}