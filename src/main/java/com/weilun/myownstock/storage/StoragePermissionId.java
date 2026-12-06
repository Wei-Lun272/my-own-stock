package com.weilun.myownstock.storage;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

// StoragePermissionEntity 的複合主鍵
@Embeddable
public class StoragePermissionId implements Serializable {

    @Column(name = "storage_id")
    private Long storageId;

    @Column(name = "user_id")
    private Long userId;

    public StoragePermissionId() {
    }

    public StoragePermissionId(Long storageId, Long userId) {
        this.storageId = storageId;
        this.userId = userId;
    }

    public Long getStorageId() {
        return storageId;
    }

    public Long getUserId() {
        return userId;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof StoragePermissionId that)) return false;
        return Objects.equals(storageId, that.storageId) && Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(storageId, userId);
    }
}
