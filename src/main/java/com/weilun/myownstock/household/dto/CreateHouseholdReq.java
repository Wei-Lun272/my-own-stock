package com.weilun.myownstock.household.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateHouseholdReq(@NotBlank @Size(max = 32) String name) {
}
