package com.company.inkafarma_project.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum ProductStatus implements EnumClass<String> {

    ACTIVE("A"),
    INACTIVE("I");

    private final String id;

    ProductStatus(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static ProductStatus fromId(String id) {
        for (ProductStatus at : ProductStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}