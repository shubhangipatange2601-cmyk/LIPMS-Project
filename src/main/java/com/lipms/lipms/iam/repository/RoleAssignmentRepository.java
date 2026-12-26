package com.lipms.lipms.iam.repository;
import com.lipms.lipms.iam.entity.RoleAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
public interface RoleAssignmentRepository extends JpaRepository<RoleAssignment, UUID> {

    List<RoleAssignment> findByUserId(UUID userId);

    List<RoleAssignment> findByAssignedBy(UUID assignedBy);

    List<RoleAssignment> findByApprovedBy(UUID approvedBy);
}
