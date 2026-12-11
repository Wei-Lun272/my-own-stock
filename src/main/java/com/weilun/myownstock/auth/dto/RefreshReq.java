package com.weilun.myownstock.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record RefreshReq(@NotBlank String refreshToken) {
}
