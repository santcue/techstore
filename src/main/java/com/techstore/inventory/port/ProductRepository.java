package com.techstore.inventory.port;

import com.techstore.inventory.domain.Product;
import java.util.Optional;

public interface ProductRepository {
    void save(Product product);
    Optional<Product> findById(String id);
    boolean existsById(String id);
}

