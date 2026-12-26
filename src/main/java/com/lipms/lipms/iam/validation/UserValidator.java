package com.lipms.lipms.iam.validation;
import com.lipms.lipms.iam.entity.User;
import com.lipms.lipms.iam.utils.EmailUtils;

public final class UserValidator {

    private UserValidator() {
    }

    public static void validateUser(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User is required");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (!EmailUtils.isValidEmail(user.getEmail())) {
            throw new IllegalArgumentException("Invalid email format");
        }

        if (user.getIdentityIssuer() == null
                || user.getIdentityIssuer().isBlank()) {
            throw new IllegalArgumentException(
                    "Identity issuer is required"
            );
        }

        if (user.getKeycloakUserId() == null
                || user.getKeycloakUserId().isBlank()) {
            throw new IllegalArgumentException(
                    "Keycloak user ID is required"
            );
        }
    }
}
