package com.techstore.inventory.adapter.memory;

import com.techstore.inventory.domain.InventoryItem;
import com.techstore.inventory.port.InventoryRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryInventoryRepository implements InventoryRepository {
    private final ConcurrentHashMap<String, InventoryItem> data = new ConcurrentHashMap<>();

    @Override public void upsert(InventoryItem item) { data.put(item.productId(), item); }

    @Override public Optional<InventoryItem> findByProductId(String productId) {
        return Optional.ofNullable(data.get(productId));
    }

    @Override public List<InventoryItem> findAll() { return new ArrayList<>(data.values()); }
}
