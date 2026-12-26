package com.lipms.lipms.iam.controller;
import com.lipms.lipms.iam.dto.request.RegistrationRequestDto;
import com.lipms.lipms.iam.dto.response.RegistrationResponseDto;
import com.lipms.lipms.iam.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponseDto> register(
            @Valid @RequestBody RegistrationRequestDto request,
            @AuthenticationPrincipal Jwt jwt) {

        RegistrationResponseDto response =
                authService.registerCustomer(request, jwt);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
