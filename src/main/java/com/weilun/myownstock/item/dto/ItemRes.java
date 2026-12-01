package com.weilun.myownstock.item.dto;

import com.weilun.myownstock.item.ItemEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ItemRes(
        Long id,
        String name,
        BigDecimal quantity,
        String unit,
        LocalDate expiryDate,
        Long storageId,
        Long categoryId
) {
    public static ItemRes from(ItemEntity itemEntity) {
        return new ItemRes(itemEntity.getId(), itemEntity.getName(), itemEntity.getQuantity(), itemEntity.getUnit(), itemEntity.getExpiryDate(), itemEntity.getStorage().getId(), itemEntity.getCategory().getId());
    }
}
