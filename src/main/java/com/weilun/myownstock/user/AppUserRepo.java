package com.weilun.myownstock.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepo extends JpaRepository<AppUserEntity, Long> {
    boolean existsByUsername(String username);
}
