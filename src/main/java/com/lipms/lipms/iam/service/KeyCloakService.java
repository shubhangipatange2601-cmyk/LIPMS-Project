package com.lipms.lipms.iam.service;
import com.lipms.lipms.iam.enums.UserRole;
import java.util.List;

    public interface KeyCloakService {

        String createUser(
                String email,
                String firstName,
                String lastName
        );

        void assignRoles(
                String keycloakUserId,
                List<UserRole> roles
        );

        void enableUser(String keycloakUserId);

        void disableUser(String keycloakUserId);

        void sendVerificationEmail(String keycloakUserId);

    }


