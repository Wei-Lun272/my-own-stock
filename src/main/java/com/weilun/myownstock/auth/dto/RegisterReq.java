package com.weilun.myownstock.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterReq(
        @NotBlank @Size(max = 16)String username,
        @NotBlank @Size(min = 8, max = 72) String password
      ) {
}
