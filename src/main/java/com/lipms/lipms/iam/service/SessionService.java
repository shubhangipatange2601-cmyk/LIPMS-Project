package com.lipms.lipms.iam.service;
import com.lipms.lipms.iam.dto.response.SessionResponseDto;
import java.util.UUID;

    public interface SessionService {

        SessionResponseDto getSession(
                UUID userId,
                UUID sessionId
        );

        void logout(
                UUID userId,
                UUID sessionId,
                String tokenId
        );

        void terminateUserSessions(UUID userId);

    }


