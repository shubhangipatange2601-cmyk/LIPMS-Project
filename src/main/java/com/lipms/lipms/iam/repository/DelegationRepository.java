package com.lipms.lipms.iam.repository;
import com.lipms.lipms.iam.entity.Delegation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;

public interface DelegationRepository extends JpaRepository<Delegation, UUID> {

    List<Delegation> findByCustomerUserId(UUID customerUserId);

    List<Delegation> findByDelegateUserId(UUID delegateUserId);
}

