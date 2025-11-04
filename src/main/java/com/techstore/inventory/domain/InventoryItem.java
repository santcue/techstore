package com.techstore.inventory.domain;

import java.util.concurrent.atomic.AtomicInteger;

public final class InventoryItem {
    private final String productId;
    private final AtomicInteger quantity;

    public InventoryItem(String productId, int initialQuantity) {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId required");
        if (initialQuantity < 0) throw new IllegalArgumentException("quantity cannot be negative");
        this.productId = productId;
        this.quantity = new AtomicInteger(initialQuantity);
    }

    public String productId() { return productId; }
    public int quantity() { return quantity.get(); }

    public int add(int delta) {
        if (delta < 0) throw new IllegalArgumentException("delta must be >= 0");
        return quantity.addAndGet(delta);
    }

    public int remove(int delta) {
        if (delta < 0) throw new IllegalArgumentException("delta must be >= 0");
        return quantity.updateAndGet(q -> {
            if (q < delta) throw new IllegalStateException("Insufficient stock");
            return q - delta;
        });
    }
}
