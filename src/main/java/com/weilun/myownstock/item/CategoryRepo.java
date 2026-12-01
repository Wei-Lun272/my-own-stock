package com.weilun.myownstock.item;

import com.weilun.myownstock.storage.StorageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<CategoryEntity, Long> {
}
