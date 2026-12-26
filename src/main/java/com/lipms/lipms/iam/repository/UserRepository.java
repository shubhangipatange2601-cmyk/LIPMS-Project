package com.lipms.lipms.iam.repository;

import com.lipms.lipms.iam.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByIdentityIssuerAndKeycloakUserId(
            String identityIssuer,
            String keycloakUserId
    );

    Optional<User> findByEmail(String email);
}