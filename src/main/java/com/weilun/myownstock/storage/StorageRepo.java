package com.weilun.myownstock.storage;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StorageRepo extends JpaRepository<StorageEntity, Long> {
}
