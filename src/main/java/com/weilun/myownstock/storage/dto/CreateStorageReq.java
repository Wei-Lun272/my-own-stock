package com.weilun.myownstock.storage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.boot.context.properties.bind.DefaultValue;

public record CreateStorageReq(
        @NotNull Long householdId,
        @NotBlank @Size(max = 64) String name,
        String location,
        Boolean shared
        ) {
}
