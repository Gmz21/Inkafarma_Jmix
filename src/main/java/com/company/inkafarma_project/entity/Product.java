package com.company.inkafarma_project.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@JmixEntity
@Table(name = "PRODUCT")
@Entity
public class Product {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "NAME", nullable = false)
    @NotNull
    private String name;

    @Column(name = "BARCODE", unique = true)
    private String barcode;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "MEASUREMENT_UNIT")
    private String measurementUnit;

    @Column(name = "STATUS")
    private String status;

    @Min(message = "Stock cannot be negative", value = 0)
    @Column(name = "CURRENT_STOCK")
    private Integer currentStock;

    @Column(name = "PURCHASE_PRICE", precision = 19, scale = 2)
    private BigDecimal purchasePrice;

    @JoinColumn(name = "SUPPLIER_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Supplier supplier;

    @Future(message = "Expiration date must be in the future.")
    @Column(name = "EXPIRATION_DATE")
    private LocalDate expirationDate;

    public ProductCategory getCategory() {
        return category == null ? null : ProductCategory.fromId(category);
    }

    public void setCategory(ProductCategory category) {
        this.category = category == null ? null : category.getId();
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock;
    }

    public ProductStatus getStatus() {
        return status == null ? null : ProductStatus.fromId(status);
    }

    public void setStatus(ProductStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public MeasurementUnit getMeasurementUnit() {
        return measurementUnit == null ? null : MeasurementUnit.fromId(measurementUnit);
    }

    public void setMeasurementUnit(MeasurementUnit measurementUnit) {
        this.measurementUnit = measurementUnit == null ? null : measurementUnit.getId();
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}