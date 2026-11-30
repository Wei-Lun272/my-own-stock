package com.weilun.myownstock.storage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface StorageRepo extends JpaRepository<StorageEntity, Long> {
}
