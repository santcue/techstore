package com.techstore.inventory.dto;

public record CreateProductCommand(String id, String name) {
    public CreateProductCommand {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name required");
    }
}
