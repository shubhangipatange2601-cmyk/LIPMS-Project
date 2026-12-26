package com.lipms.lipms.iam.entity;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.enums.RoleAssignmentStatus;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

    @Entity
    @Table(
            name = "role_assignments",
            schema = "iam"
    )
    public class RoleAssignment {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        @Column(name = "user_id", nullable = false)
        private UUID userId;

        @Enumerated(EnumType.STRING)
        @Column(name = "role", nullable = false, length = 50)
        private UserRole role;

        @Column(name = "assigned_by")
        private UUID assignedBy;

        @Column(name = "approved_by")
        private UUID approvedBy;

        @Column(name = "assigned_at")
        private OffsetDateTime assignedAt;

        @Column(name = "revoked_at")
        private OffsetDateTime revokedAt;

        @Enumerated(EnumType.STRING)
        @Column(name = "assignment_status", nullable = false, length = 50)
        private RoleAssignmentStatus assignmentStatus;

        @Column(name = "reason", columnDefinition = "TEXT")
        private String reason;

        public RoleAssignment() {
        }

        // Getters and Setters

        public UUID getId() {
            return id;
        }

        public UUID getUserId() {
            return userId;
        }

        public void setUserId(UUID userId) {
            this.userId = userId;
        }

        public UserRole getRole() {
            return role;
        }

        public void setRole(UserRole role) {
            this.role = role;
        }

        public UUID getAssignedBy() {
            return assignedBy;
        }

        public void setAssignedBy(UUID assignedBy) {
            this.assignedBy = assignedBy;
        }

        public UUID getApprovedBy() {
            return approvedBy;
        }

        public void setApprovedBy(UUID approvedBy) {
            this.approvedBy = approvedBy;
        }

        public OffsetDateTime getAssignedAt() {
            return assignedAt;
        }

        public void setAssignedAt(OffsetDateTime assignedAt) {
            this.assignedAt = assignedAt;
        }

        public OffsetDateTime getRevokedAt() {
            return revokedAt;
        }

        public void setRevokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = revokedAt;
        }

        public RoleAssignmentStatus getAssignmentStatus() {
            return assignmentStatus;
        }

        public void setAssignmentStatus(RoleAssignmentStatus assignmentStatus) {
            this.assignmentStatus = assignmentStatus;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }


