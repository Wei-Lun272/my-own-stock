package com.weilun.myownstock.storage;

import com.weilun.myownstock.household.*;
import com.weilun.myownstock.household.dto.HouseholdStoragesRes;
import com.weilun.myownstock.storage.dto.CreateStorageReq;
import com.weilun.myownstock.storage.dto.StorageRes;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StorageService {

    private final StorageRepo storageRepo;

    private final HouseholdRepo householdRepo;

    private final HouseholdMemberRepo householdMemberRepo;

    private final StoragePermissionRepo permissionRepo;

    public StorageService(StorageRepo storageRepo, HouseholdRepo householdRepo, HouseholdMemberRepo householdMemberRepo, StoragePermissionRepo permissionRepo) {
        this.storageRepo = storageRepo;
        this.householdRepo = householdRepo;
        this.householdMemberRepo = householdMemberRepo;
        this.permissionRepo = permissionRepo;
    }

    @Transactional
    public StorageRes createStorage(Long userId, CreateStorageReq req) {
        // 檢查使用者是否為該家庭成員
        if (!householdMemberRepo.existsById(new HouseholdMemberId(req.householdId(), userId))) {
            throw new HouseholdNotFoundException();
        }
        // 取得居住地
        // 前面已經檢查過 householdMemberRepo 確定能到此處已經有household存在
        HouseholdEntity household = householdRepo.getReferenceById(req.householdId());

        // 建立儲藏區
        StorageEntity storage = new StorageEntity(req.name(), household, req.location(), req.shared() == null || req.shared(), userId);
        storageRepo.save(storage);
        // 建立儲藏區許可，創建者等同於管理者
        StoragePermissionEntity storagePermission = new StoragePermissionEntity(new StoragePermissionId(storage.getId(), userId), PermissionLevel.MANAGE);
        permissionRepo.save(storagePermission);

        return StorageRes.from(storage);
    }

    /**
     * 獲取當前使用者所有（看得到）儲藏區
     */
    @Transactional(readOnly = true)
    public List<HouseholdStoragesRes> findAllAccessStorages(Long userId) {
        List<StorageEntity> storageEntityList = storageRepo.findVisibleByUserId(userId);
        Map<Long, List<StorageEntity>> collectByHouseholdId
                = storageEntityList.stream().collect(Collectors.groupingBy(s -> s.getHousehold().getId(), LinkedHashMap::new, Collectors.toList()));
        return collectByHouseholdId.values().stream().map(HouseholdStoragesRes::from).toList();
    }

    /**
     * 獲取特定儲藏區
     */
    @Transactional(readOnly = true)
    public StorageRes findStorageById(Long userId, Long storageId) {
        StorageEntity storage = storageRepo.findVisibleById(userId, storageId).orElseThrow(StorageNotFoundException::new);

        return StorageRes.from(storage);
    }
}
