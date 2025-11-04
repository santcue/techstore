package com.techstore.inventory.adapter.memory;

import com.techstore.inventory.domain.Product;
import com.techstore.inventory.port.ProductRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> data = new ConcurrentHashMap<>();

    @Override public void save(Product product) { data.put(product.id(), product); }
    @Override public Optional<Product> findById(String id) { return Optional.ofNullable(data.get(id)); }
    @Override public boolean existsById(String id) { return data.containsKey(id); }
}
