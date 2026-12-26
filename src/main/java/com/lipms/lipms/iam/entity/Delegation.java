package com.lipms.lipms.iam.entity;
import com.lipms.lipms.iam.enums.DelegationStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.OffsetDateTime;
import java.util.UUID;


@Entity
@Table(
        name = "delegations",
        schema = "iam",
        indexes = {
                @Index(name = "idx_delegations_customer", columnList = "customer_user_id"),
                @Index(name = "idx_delegations_delegate", columnList = "delegate_user_id"),
                @Index(name = "idx_delegations_status", columnList = "status")
        }
)
public class Delegation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "customer_user_id", nullable = false)
    private UUID customerUserId;

    @Column(name = "delegate_user_id", nullable = false)
    private UUID delegateUserId;

    @Column(name = "delegation_purpose", nullable = false, columnDefinition = "TEXT")
    private String delegationPurpose;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "permitted_operations", nullable = false, columnDefinition = "TEXT[]")
    private String[] permittedOperations;

    @Column(name = "consent_verified", nullable = false)
    private boolean consentVerified = false;

    @Column(name = "consent_verified_at")
    private OffsetDateTime consentVerifiedAt;

    @Column(name = "agent_assignment_verified", nullable = false)
    private boolean agentAssignmentVerified = false;

    @Column(name = "agent_assignment_verified_at")
    private OffsetDateTime agentAssignmentVerifiedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private DelegationStatus status;

    @Column(name = "valid_from", nullable = false)
    private OffsetDateTime validFrom;

    @Column(name = "expires_at", nullable = false)
    private OffsetDateTime expiresAt;

    @Column(name = "revoked_at")
    private OffsetDateTime revokedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public Delegation() {
    }

    public UUID getId() {
        return id;
    }

    public UUID getCustomerUserId() {
        return customerUserId;
    }

    public void setCustomerUserId(UUID customerUserId) {
        this.customerUserId = customerUserId;
    }

    public UUID getDelegateUserId() {
        return delegateUserId;
    }

    public void setDelegateUserId(UUID delegateUserId) {
        this.delegateUserId = delegateUserId;
    }

    public String getDelegationPurpose() {
        return delegationPurpose;
    }

    public void setDelegationPurpose(String delegationPurpose) {
        this.delegationPurpose = delegationPurpose;
    }

    public String[] getPermittedOperations() {
        return permittedOperations;
    }

    public void setPermittedOperations(String[] permittedOperations) {
        this.permittedOperations = permittedOperations;
    }

    public boolean isConsentVerified() {
        return consentVerified;
    }

    public void setConsentVerified(boolean consentVerified) {
        this.consentVerified = consentVerified;
    }

    public OffsetDateTime getConsentVerifiedAt() {
        return consentVerifiedAt;
    }

    public void setConsentVerifiedAt(OffsetDateTime consentVerifiedAt) {
        this.consentVerifiedAt = consentVerifiedAt;
    }

    public boolean isAgentAssignmentVerified() {
        return agentAssignmentVerified;
    }

    public void setAgentAssignmentVerified(boolean agentAssignmentVerified) {
        this.agentAssignmentVerified = agentAssignmentVerified;
    }

    public OffsetDateTime getAgentAssignmentVerifiedAt() {
        return agentAssignmentVerifiedAt;
    }

    public void setAgentAssignmentVerifiedAt(OffsetDateTime agentAssignmentVerifiedAt) {
        this.agentAssignmentVerifiedAt = agentAssignmentVerifiedAt;
    }

    public DelegationStatus getStatus() {
        return status;
    }

    public void setStatus(DelegationStatus status) {
        this.status = status;
    }

    public OffsetDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(OffsetDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public OffsetDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(OffsetDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public OffsetDateTime getRevokedAt() {
        return revokedAt;
    }

    public void setRevokedAt(OffsetDateTime revokedAt) {
        this.revokedAt = revokedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }
}


