package com.weilun.myownstock.storage;

import com.weilun.myownstock.storage.dto.CreateStorageReq;
import com.weilun.myownstock.storage.dto.StorageRes;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class StorageService {

    private final StorageRepo storageRepo;

    public StorageService(StorageRepo storageRepo) {
        this.storageRepo = storageRepo;
    }

    @Transactional
    public StorageRes createStorage(CreateStorageReq req) {
        StorageEntity storage = new StorageEntity();
        storage.setName(req.name());
        storage.setCreatedAt(Instant.now());
        StorageEntity storageEntity = storageRepo.save(storage);
        return StorageRes.from(storageEntity);
    }


    @Transactional(readOnly = true)
    public List<StorageRes> findAll() {
        return storageRepo.findAll().
                stream().
                map(StorageRes::from).toList();
    }
}
