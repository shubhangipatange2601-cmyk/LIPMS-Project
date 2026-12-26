package com.lipms.lipms.iam.mapper;
import com.lipms.lipms.iam.entity.User;
import com.lipms.lipms.iam.entity.UserProfile;
import com.lipms.lipms.iam.dto.response.UserProfileResponseDto;
import com.lipms.lipms.iam.dto.response.UserResponseDto;
import com.lipms.lipms.iam.enums.UserRole;

import java.util.Collections;
import java.util.Set;

public class UserMapper {

    public UserProfileResponseDto toUserProfileResponseDto(
            UserProfile profile) {

        if (profile == null) {
            return null;
        }

        return new UserProfileResponseDto(
                profile.getId(),
                profile.getUserId(),
                profile.getFirstName(),
                profile.getMiddleName(),
                profile.getLastName(),
                profile.getPhoneNumber(),
                profile.getCountryCode() != null
                        ? profile.getCountryCode().name() : null,
                profile.getStateCode(),
                profile.getPreferredLanguage(),
                profile.getPreferredContactMethod() != null
                        ? profile.getPreferredContactMethod().name() : null,
                profile.getEmailVerificationStatus(),
                profile.getPhoneVerificationStatus(),
                profile.getPartyId(),
                profile.getCreatedAt(),
                profile.getUpdatedAt()
        );
    }

    public UserResponseDto toUserResponseDto(
            User user,
            UserProfile profile,
            Set<UserRole> roles,
            boolean emailVerified) {

        if (user == null) {
            return null;
        }

        return new UserResponseDto(
                user.getId(),
                profile != null ? profile.getFirstName() : null,
                profile != null ? profile.getLastName() : null,
                user.getEmail(),
                user.getUserType(),
                roles != null ? roles : Collections.emptySet(),
                user.getStatus(),
                emailVerified,
                user.getCreatedAt()
        );
    }
}
