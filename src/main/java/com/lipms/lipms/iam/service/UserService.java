package com.lipms.lipms.iam.service;
import com.lipms.lipms.iam.dto.request.ProfileUpdateRequestDto;
import com.lipms.lipms.iam.dto.request.StaffCreateRequestDto;
import com.lipms.lipms.iam.dto.request.UserStatusRequestDto;
import com.lipms.lipms.iam.dto.response.UserProfileResponseDto;
import com.lipms.lipms.iam.dto.response.UserResponseDto;

import java.util.UUID;

public interface UserService {

    // Get user by ID
    UserResponseDto getUserById(UUID userId);

    // Get user profile
    UserProfileResponseDto getUserProfile(UUID userId);

    // Update user profile
    UserProfileResponseDto updateUserProfile(
            UUID userId,
            ProfileUpdateRequestDto request
    );

    // Create staff user
    UserResponseDto createStaffUser(StaffCreateRequestDto requestDto);

    // Update user status
    void updateUserStatus(
            UUID userId,
            UserStatusRequestDto requestDto
    );
}
