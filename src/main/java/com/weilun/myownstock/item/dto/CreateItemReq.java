package com.weilun.myownstock.item.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateItemReq(
        @NotNull Long storageId,
        @NotNull Long categoryId,
        @NotBlank String name,
        @NotNull BigDecimal quantity,
        @NotBlank String unit,
        LocalDate expiryDate,
        BigDecimal alertQuantity,
        @NotNull BigDecimal price,
        String store
        ) {
}
