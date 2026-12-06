package com.weilun.myownstock.household;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HouseholdMemberRepo extends JpaRepository<HouseholdMemberEntity, HouseholdMemberId> {
}
