package com.techstore.inventory.domain;

import java.util.Objects;

public record Product(String id, String name) {
    public Product {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Product id is required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name is required");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product that = (Product) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
