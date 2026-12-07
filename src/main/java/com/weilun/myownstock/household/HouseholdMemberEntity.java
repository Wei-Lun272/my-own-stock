package com.weilun.myownstock.household;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "household_member")
public class HouseholdMemberEntity {

    @EmbeddedId
    private HouseholdMemberId id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HouseholdRole role;

    @CreationTimestamp
    private Instant createdAt;

    protected HouseholdMemberEntity() {
    }

    public HouseholdMemberEntity(HouseholdMemberId id, HouseholdRole role) {
        this.id = id;
        this.role = role;
    }

    public HouseholdMemberId getId() {
        return id;
    }

    public void setId(HouseholdMemberId id) {
        this.id = id;
    }

    public HouseholdRole getRole() {
        return role;
    }

    public void setRole(HouseholdRole role) {
        this.role = role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
