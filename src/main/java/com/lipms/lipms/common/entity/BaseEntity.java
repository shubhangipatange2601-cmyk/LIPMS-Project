package com.lipms.lipms.common.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Version;

import java.time.Instant;
import java.util.UUID;

    @MappedSuperclass
    public abstract class BaseEntity {

        @Id
        @Column(
                columnDefinition = "uuid",
                updatable = false,
                nullable = false
        )
        private UUID id = UUID.randomUUID();

        @Version
        private long version;

        @Column(name = "created_at", nullable = false, updatable = false)
        private Instant createdAt;

        @Column(name = "created_by", updatable = false)
        private String createdBy;

        @Column(name = "updated_at")
        private Instant updatedAt;

        @Column(name = "updated_by")
        private String updatedBy;

        @PrePersist
        protected void onCreate() {
            this.createdAt = Instant.now();
        }

        @PreUpdate
        protected void onUpdate() {
            this.updatedAt = Instant.now();
        }

        public UUID getId() {
            return id;
        }

        public long getVersion() {
            return version;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public String getCreatedBy() {
            return createdBy;
        }

        public Instant getUpdatedAt() {
            return updatedAt;
        }

        public String getUpdatedBy() {
            return updatedBy;
        }

        public void setCreatedBy(String createdBy) {
            this.createdBy = createdBy;
        }

        public void setUpdatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
        }
    }


