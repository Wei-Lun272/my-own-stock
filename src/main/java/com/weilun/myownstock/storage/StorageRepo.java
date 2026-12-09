package com.weilun.myownstock.storage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StorageRepo extends JpaRepository<StorageEntity, Long> {
    /**
     * 獲取該使用者所有有權限的儲藏區
     */
    @Query("""
    SELECT s FROM StorageEntity s
    JOIN FETCH s.household h
    WHERE EXISTS (SELECT 1 FROM StoragePermissionEntity p
                  WHERE p.id.storageId = s.id AND p.id.userId = :userId)
       OR (s.shared = true
           AND EXISTS (SELECT 1 FROM HouseholdMemberEntity m
               WHERE m.id.householdId = s.household.id AND m.id.userId = :userId))
    ORDER BY h.id, s.id
    """)
    List<StorageEntity> findVisibleByUserId(@Param("userId") Long userId);

    /**
     * 獲取特定儲藏區
     * 使用者需有該儲藏區的權限才能查看
     */
    @Query("""
            SELECT s FROM StorageEntity s
            JOIN FETCH s.household h
            WHERE s.id = :storageId
                AND (
                    EXISTS (
                        SELECT 1 FROM StoragePermissionEntity p
                        WHERE p.id.storageId = s.id AND p.id.userId = :userId)
                    OR (s.shared = true
                       AND 
                       EXISTS (
                            SELECT 1 FROM HouseholdMemberEntity m
                            WHERE m.id.householdId = s.household.id AND m.id.userId = :userId
                            )
                        )
                )
            
            """)
    Optional<StorageEntity> findVisibleById(@Param("userId") Long userId, @Param("storageId") Long storageId);
}
