package com.weilun.myownstock.household;

public class HouseholdNotFoundException extends RuntimeException {
    public HouseholdNotFoundException() {
        super("該居住地不存在");
    }
}
