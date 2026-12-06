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

    public StoragePermissionId getId() {
        return id;
    }

    public void setId(StoragePermissionId id) {
        this.id = id;
    }

    public PermissionLevel getLevel() {
        return level;
    }

    public void setLevel(PermissionLevel level) {
        this.level = level;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
