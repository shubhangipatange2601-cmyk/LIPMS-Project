
package com.lipms.lipms.iam.service.impl;

import com.lipms.lipms.iam.dto.request.ProfileUpdateRequestDto;
import com.lipms.lipms.iam.dto.request.StaffCreateRequestDto;
import com.lipms.lipms.iam.dto.request.UserStatusRequestDto;
import com.lipms.lipms.iam.dto.response.UserProfileResponseDto;
import com.lipms.lipms.iam.dto.response.UserResponseDto;
import com.lipms.lipms.iam.entity.User;
import com.lipms.lipms.iam.entity.UserProfile;
import com.lipms.lipms.iam.entity.RoleAssignment;
import com.lipms.lipms.iam.enums.CountryCode;
import com.lipms.lipms.iam.enums.ContactMethod;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.enums.UserStatus;
import com.lipms.lipms.iam.enums.VerificationStatus;
import com.lipms.lipms.iam.exception.UserNotFoundException;
import com.lipms.lipms.iam.repository.UserRepository;
import com.lipms.lipms.iam.repository.UserProfileRepository;
import com.lipms.lipms.iam.repository.RoleAssignmentRepository;
import com.lipms.lipms.iam.service.UserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final RoleAssignmentRepository roleAssignmentRepository;

    public UserServiceImpl(
            UserRepository userRepository,
            UserProfileRepository userProfileRepository,
            RoleAssignmentRepository roleAssignmentRepository
    ) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.roleAssignmentRepository = roleAssignmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(UUID userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found: " + userId));

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User profile not found: " + userId));

        Set<UserRole> roles = roleAssignmentRepository.findByUserId(userId)
                .stream()
                .filter(assignment ->
                        assignment.getRevokedAt() == null
                                && assignment.getAssignmentStatus() != null
                                && "ACTIVE".equals(
                                assignment.getAssignmentStatus().name()))
                .map(RoleAssignment::getRole)
                .collect(Collectors.toSet());

        boolean emailVerified =
                profile.getEmailVerificationStatus() == VerificationStatus.VERIFIED;

        return new UserResponseDto(
                user.getId(),
                profile.getFirstName(),
                profile.getLastName(),
                user.getEmail(),
                user.getUserType(),
                roles,
                user.getStatus(),
                emailVerified,
                user.getCreatedAt()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponseDto getUserProfile(UUID userId) {

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User profile not found: " + userId));

        return mapToProfileResponse(profile);
    }

    @Override
    @Transactional
    public UserProfileResponseDto updateUserProfile(
            UUID userId,
            ProfileUpdateRequestDto request
    ) {

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User profile not found: " + userId));

        if (request.getFirstName() != null) {
            profile.setFirstName(request.getFirstName());
        }

        if (request.getMiddleName() != null) {
            profile.setMiddleName(request.getMiddleName());
        }

        if (request.getLastName() != null) {
            profile.setLastName(request.getLastName());
        }

        if (request.getPhoneNumber() != null) {
            profile.setPhoneNumber(request.getPhoneNumber());
        }

        if (request.getCountryCode() != null) {
            profile.setCountryCode(CountryCode.valueOf(request.getCountryCode()));
        }

        if (request.getStateCode() != null) {
            profile.setStateCode(request.getStateCode());
        }

        if (request.getPreferredLanguage() != null) {
            profile.setPreferredLanguage(request.getPreferredLanguage());
        }

        if (request.getPreferredContactMethod() != null) {
            profile.setPreferredContactMethod(
                    ContactMethod.valueOf(request.getPreferredContactMethod()));
        }

        UserProfile updatedProfile = userProfileRepository.save(profile);

        return mapToProfileResponse(updatedProfile);
    }

    @Override
    @Transactional
    public UserResponseDto createStaffUser(StaffCreateRequestDto requestDto) {

        throw new UnsupportedOperationException(
                "Staff user creation is not implemented yet"
        );
    }

    @Override
    @Transactional
    public void updateUserStatus(
            UUID userId,
            UserStatusRequestDto requestDto
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found: " + userId));

        //user.setStatus(UserStatus.valueOf(requestDto.status()));
        user.setStatus(requestDto.status());

        userRepository.save(user);
    }

    private UserProfileResponseDto mapToProfileResponse(UserProfile profile) {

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
}
