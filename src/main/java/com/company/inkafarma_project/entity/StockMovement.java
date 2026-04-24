package com.company.inkafarma_project.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "STOCK_MOVEMENT")
@Entity
public class StockMovement {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @JoinColumn(name = "PRODUCT_ID", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Product product;

    @NotNull
    @Column(name = "TYPE_", nullable = false)
    private String type;

    @Min(message = "Quantity must be greater than 0.", value = 1)
    @Column(name = "QUANTITY", nullable = false)
    @NotNull
    private Integer quantity;

    @FutureOrPresent(message = "Movement date cannot be in the past.")
    @Column(name = "MOVEMENT_DATE", nullable = false)
    @NotNull
    private LocalDateTime movementDate;

    @Lob
    @Column(name = "REASON")
    private String reason;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(LocalDateTime movementDate) {
        this.movementDate = movementDate;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public MovementType getType() {
        return type == null ? null : MovementType.fromId(type);
    }

    public void setType(MovementType type) {
        this.type = type == null ? null : type.getId();
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}