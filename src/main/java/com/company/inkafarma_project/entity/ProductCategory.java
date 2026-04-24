package com.company.inkafarma_project.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum ProductCategory implements EnumClass<String> {

    MEDICINE("M"),
    SUPPLY("S"),
    MEDICAL_DEVICE("D"),
    PERSONAL_CARE("P");

    private final String id;

    ProductCategory(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static ProductCategory fromId(String id) {
        for (ProductCategory at : ProductCategory.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}