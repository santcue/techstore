package com.techstore.inventory.domain;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Order {
    private final String id;
    private final Instant createdAt;
    private final List<OrderLine> lines;
    private final String customerEmail;

    public Order(String id, Instant createdAt, List<OrderLine> lines, String customerEmail) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Order id is required");
        if (createdAt == null) throw new IllegalArgumentException("createdAt is required");
        if (lines == null || lines.isEmpty()) throw new IllegalArgumentException("Order lines are required");
        if (customerEmail == null || customerEmail.isBlank()) throw new IllegalArgumentException("Customer email required");
        this.id = id;
        this.createdAt = createdAt;
        this.lines = List.copyOf(lines);
        this.customerEmail = customerEmail;
    }

    public String id() { return id; }
    public Instant createdAt() { return createdAt; }
    public List<OrderLine> lines() { return Collections.unmodifiableList(lines); }
    public String customerEmail() { return customerEmail; }

    public int totalQuantity() {
        return lines.stream().mapToInt(OrderLine::quantity).sum();
    }
}
