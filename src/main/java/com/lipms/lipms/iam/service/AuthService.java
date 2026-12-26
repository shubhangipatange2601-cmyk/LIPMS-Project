package com.lipms.lipms.iam.service;

import com.lipms.lipms.iam.dto.request.RegistrationRequestDto;
import com.lipms.lipms.iam.dto.response.RegistrationResponseDto;

import org.springframework.security.oauth2.jwt.Jwt;

public interface AuthService {

    RegistrationResponseDto registerCustomer(
            RegistrationRequestDto request,
            Jwt jwt
    );
}
