package com.weilun.myownstock.storage;

import com.weilun.myownstock.common.logging.LogExecutionTime;
import com.weilun.myownstock.household.dto.HouseholdStoragesRes;
import com.weilun.myownstock.storage.dto.CreateStorageReq;
import com.weilun.myownstock.storage.dto.StorageRes;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/storages")
public class StorageController {

    private final StorageService storageService;

    public StorageController(StorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping
    @LogExecutionTime
    @ResponseStatus(HttpStatus.CREATED)
    public StorageRes createStorage(
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody CreateStorageReq req){
        return storageService.createStorage(userId, req);
    }

    @GetMapping
    @LogExecutionTime
    public List<HouseholdStoragesRes> getAllVisibleStorages(
            @AuthenticationPrincipal Long userId
    ) {
        return storageService.findAllAccessStorages(userId);
    }

    @GetMapping("/{storageId}")
    @LogExecutionTime
    public StorageRes getVisibleStorageById(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long storageId){
        return storageService.findStorageById(userId, storageId);
    }
}
