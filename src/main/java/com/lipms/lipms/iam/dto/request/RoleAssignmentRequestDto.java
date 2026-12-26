package com.lipms.lipms.iam.dto.request;
import com.lipms.lipms.iam.enums.UserRole;

    public class RoleAssignmentRequestDto {

        private UserRole role;
        private String reason;

        public RoleAssignmentRequestDto() {
        }

        public UserRole getRole() {
            return role;
        }

        public void setRole(UserRole role) {
            this.role = role;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

