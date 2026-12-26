package com.lipms.lipms.iam.utils;
import com.lipms.lipms.iam.entity.UserProfile;

public final class UserUtils {

    private UserUtils() {
    }

    // Generate full name from user profile
    public static String getFullName(UserProfile profile) {

        if (profile == null) {
            return null;
        }

        StringBuilder fullName = new StringBuilder();

        addNamePart(fullName, profile.getFirstName());
        addNamePart(fullName, profile.getMiddleName());
        addNamePart(fullName, profile.getLastName());

        return fullName.isEmpty() ? null : fullName.toString();
    }

    private static void addNamePart(StringBuilder fullName, String name) {

        if (name != null && !name.isBlank()) {

            if (!fullName.isEmpty()) {
                fullName.append(" ");
            }

            fullName.append(name.trim());
        }
    }
}


