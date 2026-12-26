package com.lipms.lipms.iam.mapper;
import com.lipms.lipms.iam.dto.request.DelegationRequestDto;
import com.lipms.lipms.iam.entity.Delegation;

public class DelegationMapper {

    public Delegation toEntity(DelegationRequestDto dto) {

        if (dto == null) {
            return null;
        }

        Delegation delegation = new Delegation();

        delegation.setCustomerUserId(dto.customerUserId());
        delegation.setDelegateUserId(dto.delegateUserId());
        delegation.setDelegationPurpose(dto.purpose());
        delegation.setPermittedOperations(
                dto.permittedOperations().toArray(new String[0])
        );
        delegation.setExpiresAt(dto.expiresAt());

        return delegation;
    }
}
