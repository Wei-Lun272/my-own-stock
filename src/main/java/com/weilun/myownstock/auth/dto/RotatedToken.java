package com.weilun.myownstock.auth.dto;

public record RotatedToken(Long userId, String refreshToken) {
}
