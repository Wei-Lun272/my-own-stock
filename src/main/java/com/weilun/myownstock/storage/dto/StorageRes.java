package com.weilun.myownstock.storage.dto;

import com.weilun.myownstock.storage.StorageEntity;

import java.time.Instant;
import java.time.LocalDateTime;

public record StorageRes(Long id, String name, Instant createdAt) {

    public static StorageRes from(StorageEntity storageEntity) {
        return new StorageRes(storageEntity.getId(), storageEntity.getName(), storageEntity.getCreatedAt());
    }
}
