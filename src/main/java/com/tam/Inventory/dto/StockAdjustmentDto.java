package com.tam.Inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class StockAdjustmentDto {

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    // No-argument Constructor
    public StockAdjustmentDto() {}

    // All-arguments Constructor
    public StockAdjustmentDto(Integer quantity) {
        this.quantity = quantity;
    }

    // Getter
    public Integer getQuantity() {
        return quantity;
    }

    // Setter
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
