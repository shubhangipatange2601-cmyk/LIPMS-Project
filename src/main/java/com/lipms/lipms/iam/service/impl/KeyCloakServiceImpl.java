package com.lipms.lipms.iam.service.impl;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.service.KeyCloakService;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class KeyCloakServiceImpl implements KeyCloakService {

        @Override
        public String createUser(
                String email,
                String firstName,
                String lastName
        ) {
            // Keycloak user creation logic
            throw new UnsupportedOperationException("Not implemented yet");
        }

        @Override
        public void assignRoles(
                String keycloakUserId,
                List<UserRole> roles
        ) {
            throw new UnsupportedOperationException("Not implemented yet");
        }

        @Override
        public void enableUser(String keycloakUserId) {
            throw new UnsupportedOperationException("Not implemented yet");
        }

        @Override
        public void disableUser(String keycloakUserId) {
            throw new UnsupportedOperationException("Not implemented yet");
        }

        @Override
        public void sendVerificationEmail(String keycloakUserId) {
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }



