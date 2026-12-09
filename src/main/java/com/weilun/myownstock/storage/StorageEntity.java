package com.weilun.myownstock.storage;

import com.weilun.myownstock.household.HouseholdEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "storage")
public class StorageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "household_id")
    private HouseholdEntity household;

    // 詳細地點描述，比如臥室衣櫃上方、儲藏室左邊數來第二個櫃子等
    private String location;

    @Column(nullable = false)
    private Boolean shared;

    // 由哪一個使用者 id 創建的
    @Column(name = "created_by")
    private Long createdBy;

    @CreationTimestamp
    private Instant createdAt;

    protected StorageEntity() {
    }

    public StorageEntity(String name, HouseholdEntity household, String location, Boolean shared, Long createdBy) {
        this.name = name;
        this.household = household;
        this.location = location;
        this.shared = shared;
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public HouseholdEntity getHousehold() {
        return household;
    }

    public String getLocation() {
        return location;
    }

    public Boolean getShared() {
        return shared;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
