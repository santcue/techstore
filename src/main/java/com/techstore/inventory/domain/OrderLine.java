package com.techstore.inventory.domain;

public record OrderLine(String productId, int quantity) {
    public OrderLine {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be > 0");
    }
}
