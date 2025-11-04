package com.techstore.inventory.port;

import com.techstore.inventory.domain.Order;

public interface OrderRepository {
    void save(Order order);
}
