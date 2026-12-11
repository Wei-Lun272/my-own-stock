package com.weilun.myownstock.auth.dto;

public record LoginRes(
        String accessToken,
        String tokenType,
        Long expiresIn,
        String refreshToken
) {
}
