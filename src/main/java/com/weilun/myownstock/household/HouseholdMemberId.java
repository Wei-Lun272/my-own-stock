package com.weilun.myownstock.household;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

// HouseholdEntity 的複合主鍵
@Embeddable
public class HouseholdMemberId implements Serializable {

    @Column(name = "household_id")
    private Long householdId;

    @Column(name = "user_id")
    private Long userId;

    protected HouseholdMemberId() {
    }

    public HouseholdMemberId(Long householdId, Long userId) {
        this.householdId = householdId;
        this.userId = userId;
    }

    public Long getHouseholdId() {
        return householdId;
    }

    public Long getUserId() {
        return userId;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof HouseholdMemberId that)) return false;
        return Objects.equals(householdId, that.householdId) && Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(householdId, userId);
    }
}
