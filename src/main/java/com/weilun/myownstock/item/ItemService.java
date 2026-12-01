package com.weilun.myownstock.item;

import com.weilun.myownstock.item.dto.CreateItemReq;
import com.weilun.myownstock.item.dto.ItemRes;
import com.weilun.myownstock.storage.StorageEntity;
import com.weilun.myownstock.storage.StorageRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class ItemService {

    private final ItemRepo itemRepo;

    private final CategoryRepo categoryRepo;

    private final StorageRepo storageRepo;

    private final PriceRecordRepo priceRecordRepo;

    public ItemService(ItemRepo itemRepo, CategoryRepo categoryRepo, StorageRepo storageRepo, PriceRecordRepo priceRecordRepo) {
        this.itemRepo = itemRepo;
        this.categoryRepo = categoryRepo;
        this.storageRepo = storageRepo;
        this.priceRecordRepo = priceRecordRepo;
    }

    @Transactional
    public ItemRes createItem(CreateItemReq req){
        try {
            StorageEntity storage = storageRepo.findById(req.storageId()).orElseThrow();
            CategoryEntity category = categoryRepo.findById(req.categoryId()).orElseThrow();

            // 物品本身
            ItemEntity item = new ItemEntity();

            item.setName(req.name());
            item.setQuantity(req.quantity());
            item.setAlertQuantity(req.alertQuantity());
            item.setExpiryDate(req.expiryDate());
            item.setUnit(req.unit());
            item.setStorage(storage);
            item.setCategory(category);
            item = itemRepo.save(item);

            // 購買記錄
            PriceRecordEntity priceRecord = new PriceRecordEntity();
            priceRecord.setItem(item);
            priceRecord.setPrice(req.price());
            priceRecord.setQuantity(req.quantity());
            priceRecord.setStore(req.store());
            priceRecord.setPurchasedAt(LocalDate.now());
            priceRecordRepo.save(priceRecord);

            return ItemRes.from(item);
        } catch (Exception e) {
            throw e;
        }


    }
}
