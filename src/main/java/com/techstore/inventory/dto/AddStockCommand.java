package com.techstore.inventory.dto;

public record AddStockCommand(String productId, int quantity) {
    public AddStockCommand {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be > 0");
    }
}
