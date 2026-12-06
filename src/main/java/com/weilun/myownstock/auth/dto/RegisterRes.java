package com.weilun.myownstock.auth.dto;

import com.weilun.myownstock.user.AppUserEntity;

public record RegisterRes(
        Long id,
        String username
) {
    public RegisterRes from(AppUserEntity appUserEntity) {
        return new RegisterRes(appUserEntity.getId(), appUserEntity.getUsername());
    }
}
