package com.weilun.myownstock.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepo extends JpaRepository<AppUserEntity, Long> {

    boolean existsByUsername(String username);

    Optional<AppUserEntity> findByUsername(String username);
}
