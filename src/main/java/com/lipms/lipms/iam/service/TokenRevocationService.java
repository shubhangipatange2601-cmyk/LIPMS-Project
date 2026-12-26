package com.lipms.lipms.iam.service;
import java.util.UUID;

    public interface TokenRevocationService {

        void revokeToken(
                String tokenId,
                long expirationTime
        );

        void revokeSession(UUID sessionId);

        void revokeUserTokens(UUID userId);

        boolean isTokenRevoked(String tokenId);

        boolean isSessionRevoked(UUID sessionId);

    }


