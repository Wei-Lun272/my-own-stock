package com.weilun.myownstock.storage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateStorageReq(@NotBlank @Size(max = 64) String name) {
}
