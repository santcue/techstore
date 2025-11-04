package com.techstore.inventory.dto;

import java.util.List;

public record CreateOrderCommand(String orderId, String customerEmail, List<OrderLineDto> lines) {
    public CreateOrderCommand {
        if (orderId == null || orderId.isBlank()) throw new IllegalArgumentException("orderId required");
        if (customerEmail == null || customerEmail.isBlank()) throw new IllegalArgumentException("email required");
        if (lines == null || lines.isEmpty()) throw new IllegalArgumentException("lines required");
    }
}
