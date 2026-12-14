package com.weilun.myownstock.household.dto;

import com.weilun.myownstock.household.HouseholdEntity;
import com.weilun.myownstock.storage.StorageEntity;
import com.weilun.myownstock.storage.dto.StorageRes;

import java.util.List;

public record HouseholdStoragesRes(Long storage, String householdName, List<StorageRes> storages) {

    /**
     *  回傳同一個居住地的儲藏區
     */
    public static HouseholdStoragesRes from(List<StorageEntity> storageEntities) {
        HouseholdEntity household = storageEntities.get(0).getHousehold();
        List<StorageRes> storageResList = storageEntities.stream().map(StorageRes::from).toList();
        return  new HouseholdStoragesRes(household.getId(), household.getName(), storageResList);
    }
}
