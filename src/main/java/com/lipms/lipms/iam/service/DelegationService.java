package com.lipms.lipms.iam.service;
import com.lipms.lipms.iam.dto.request.DelegationRequestDto;
import java.util.UUID;

    public interface DelegationService {

        UUID createDelegation(
                DelegationRequestDto request,
                UUID requestedBy
        );

        void revokeDelegation(
                UUID delegationId,
                UUID revokedBy,
                String reason
        );

        boolean isDelegationValid(
                UUID customerUserId,
                UUID delegateUserId,
                String operation
        );

    }


