package com.weilun.myownstock.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepo extends JpaRepository<RefreshTokenEntity, Long> {
    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);

    /**
     * 將特定使用者的有效refresh_token撤銷
     *
     * @param now 撤銷時間
     * @param userId 使用者ＩＤ
     * @return 受影響的行數
     */
    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE RefreshTokenEntity t
            SET t.revokedAt = :now
            WHERE t.userId = :userId
                  AND t.revokedAt IS NULL
            """)
    int revokeAllActiveByUserId(@Param("now") Instant now, @Param("userId") Long userId);
}
