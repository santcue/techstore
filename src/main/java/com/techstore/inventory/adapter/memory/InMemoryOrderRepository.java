package com.techstore.inventory.adapter.memory;

import com.techstore.inventory.domain.Order;
import com.techstore.inventory.port.OrderRepository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> data = new ConcurrentHashMap<>();
    @Override public void save(Order order) { data.put(order.id(), order); }
}
