package com.techstore.inventory.port;

import com.techstore.inventory.domain.InventoryItem;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    void upsert(InventoryItem item);
    Optional<InventoryItem> findByProductId(String productId);
    List<InventoryItem> findAll();
}
