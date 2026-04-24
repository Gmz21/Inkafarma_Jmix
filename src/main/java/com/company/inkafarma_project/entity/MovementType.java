package com.company.inkafarma_project.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum MovementType implements EnumClass<String> {

    ENTER("E"),
    EXIT("S");

    private final String id;

    MovementType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static MovementType fromId(String id) {
        for (MovementType at : MovementType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}