package com.weilun.myownstock.storage;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "storage_permission")
public class StoragePermissionEntity {

    @EmbeddedId
    private StoragePermissionId id;

    @Enumerated(EnumType.STRING)
    @Column(name = "level")
    private PermissionLevel level;

    @CreationTimestamp
    private Instant createdAt;

    protected StoragePermissionEntity() {
    }

    public StoragePermissionEntity(StoragePermissionId id, PermissionLevel level) {
        this.id = id;
        this.level = level;
    }

    public StoragePermissionId getId() {
        return id;
    }

    public PermissionLevel getLevel() {
        return level;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
