
package com.lipms.lipms.iam.controller;

import com.lipms.lipms.iam.dto.request.StaffCreateRequestDto;
import com.lipms.lipms.iam.dto.request.UserStatusRequestDto;
import com.lipms.lipms.iam.dto.response.UserResponseDto;
import com.lipms.lipms.iam.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    // Create Staff User
    @PostMapping
    public ResponseEntity<UserResponseDto> createStaffUser(
            @Valid @RequestBody StaffCreateRequestDto requestDto) {

        UserResponseDto response = userService.createStaffUser(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Update User Status
    @PatchMapping("/{userId}/status")
    public ResponseEntity<Void> updateUserStatus(
            @PathVariable UUID userId,
            @Valid @RequestBody UserStatusRequestDto requestDto) {

        userService.updateUserStatus(userId, requestDto);

        return ResponseEntity.noContent().build();
    }
}
