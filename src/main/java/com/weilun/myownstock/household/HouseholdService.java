package com.weilun.myownstock.household;

import com.weilun.myownstock.household.dto.CreateHouseholdReq;
import com.weilun.myownstock.household.dto.HouseholdRes;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HouseholdService {

    private final HouseholdRepo householdRepo;

    private final HouseholdMemberRepo householdMemberRepo;

    public HouseholdService(HouseholdRepo householdRepo, HouseholdMemberRepo householdMemberRepo) {
        this.householdRepo = householdRepo;
        this.householdMemberRepo = householdMemberRepo;
    }

    @Transactional
    public HouseholdRes create(Long userId, CreateHouseholdReq req) {
        HouseholdEntity householdEntity = new HouseholdEntity(req.name());
        householdRepo.save(householdEntity);

        HouseholdMemberEntity householdMember = new HouseholdMemberEntity(new HouseholdMemberId(householdEntity.getId(), userId), HouseholdRole.MANAGE);
        householdMemberRepo.save(householdMember);
        return new HouseholdRes(householdEntity.getId(), householdEntity.getName(), householdMember.getRole().name());
    }
}
