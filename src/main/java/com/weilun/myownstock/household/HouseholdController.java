package com.weilun.myownstock.household;

import com.weilun.myownstock.household.dto.CreateHouseholdReq;
import com.weilun.myownstock.household.dto.HouseholdRes;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/households")
public class HouseholdController {

    private final HouseholdService householdService;

    public HouseholdController(HouseholdService householdService) {
        this.householdService = householdService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HouseholdRes createHousehold(
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody CreateHouseholdReq req
            ) {
        return householdService.create(userId, req);
    }
}
