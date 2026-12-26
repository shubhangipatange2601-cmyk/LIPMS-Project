package com.lipms.lipms.iam.service.impl;
import com.lipms.lipms.iam.dto.request.RegistrationRequestDto;
import com.lipms.lipms.iam.dto.response.RegistrationResponseDto;
import com.lipms.lipms.iam.entity.User;
import com.lipms.lipms.iam.entity.UserProfile;
import com.lipms.lipms.iam.enums.CountryCode;
import com.lipms.lipms.iam.enums.UserRole;
import com.lipms.lipms.iam.enums.UserStatus;
import com.lipms.lipms.iam.enums.UserType;
import com.lipms.lipms.iam.enums.VerificationStatus;
import com.lipms.lipms.iam.exception.EmailNotVerifiedException;
import com.lipms.lipms.iam.exception.UserAlreadyExistsException;
import com.lipms.lipms.iam.repository.UserProfileRepository;
import com.lipms.lipms.iam.repository.UserRepository;
import com.lipms.lipms.iam.service.AuthService;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;

    public AuthServiceImpl(
            UserRepository userRepository,
            UserProfileRepository userProfileRepository
    ) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    @Transactional
    public RegistrationResponseDto registerCustomer(
            RegistrationRequestDto request,
            Jwt jwt
    ) {

        // Step 1: Read identity details from validated Keycloak JWT
        String keycloakUserId = jwt.getSubject();

        String identityIssuer = jwt.getIssuer().toString();

        String email = jwt.getClaimAsString("email");

        Boolean emailVerified =
                jwt.getClaimAsBoolean("email_verified");

        // Step 2: Verify email
        if (!Boolean.TRUE.equals(emailVerified)) {
            throw new EmailNotVerifiedException(
                    "Email verification is required"
            );
        }

        // Step 3: Check duplicate identity
        if (userRepository
                .findByIdentityIssuerAndKeycloakUserId(
                        identityIssuer,
                        keycloakUserId
                ).isPresent()) {

            throw new UserAlreadyExistsException(
                    "User already exists"
            );
        }

        // Step 4: Check duplicate email
        if (email != null &&
                userRepository.findByEmail(email).isPresent()) {

            throw new UserAlreadyExistsException(
                    "Email is already registered"
            );
        }

        // Step 5: Validate registration request
        if (!Boolean.TRUE.equals(request.getTermsAccepted())) {
            throw new IllegalArgumentException(
                    "Terms and conditions must be accepted"
            );
        }

        if (!"US".equals(request.getCountryCode())) {
            throw new IllegalArgumentException(
                    "Only US customers can register"
            );
        }

        // Step 6: Create local User
        User user = new User();

        user.setKeycloakUserId(keycloakUserId);
        user.setIdentityIssuer(identityIssuer);
        user.setEmail(email);
        user.setUserType(UserType.CUSTOMER);
        user.setStatus(UserStatus.PENDING);

        User savedUser = userRepository.save(user);

        // Step 7: Create User Profile
        UserProfile profile = new UserProfile();

        profile.setUserId(savedUser.getId());
        profile.setFirstName(request.getFirstName());
        profile.setMiddleName(request.getMiddleName());
        profile.setLastName(request.getLastName());
        profile.setPhoneNumber(request.getPhoneNumber());

        profile.setCountryCode(
                CountryCode.valueOf(request.getCountryCode())
        );

        profile.setStateCode(request.getStateCode());
        profile.setPreferredLanguage(
                request.getPreferredLanguage()
        );

        profile.setEmailVerificationStatus(
                VerificationStatus.VERIFIED
        );

        profile.setPhoneVerificationStatus(
                VerificationStatus.PENDING
        );

        userProfileRepository.save(profile);

        // Step 8: Return registration response
        return new RegistrationResponseDto(
                savedUser.getId(),
                savedUser.getEmail(),
                UserRole.CUSTOMER,
                savedUser.getStatus()
        );
    }
}

