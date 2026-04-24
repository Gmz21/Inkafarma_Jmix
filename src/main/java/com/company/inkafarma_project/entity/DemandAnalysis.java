package com.company.inkafarma_project.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.entity.annotation.JmixId;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Entity;

import java.util.UUID;

@JmixEntity
public class DemandAnalysis {
    @JmixGeneratedValue
    @JmixId
    private UUID id;

    private String productName;

    private Integer totalEntries;

    private Integer totalExits;

    public Integer getTotalExits() {
        return totalExits;
    }

    public void setTotalExits(Integer totalExits) {
        this.totalExits = totalExits;
    }

    public Integer getTotalEntries() {
        return totalEntries;
    }

    public void setTotalEntries(Integer totalEntries) {
        this.totalEntries = totalEntries;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}