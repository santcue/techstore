package com.techstore.inventory;

import com.techstore.inventory.adapter.memory.*;
import com.techstore.inventory.app.InventoryService;
import com.techstore.inventory.app.OrderService;
import com.techstore.inventory.dto.AddStockCommand;
import com.techstore.inventory.dto.CreateOrderCommand;
import com.techstore.inventory.dto.OrderLineDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);
    private static final String PRODUCT_ID_KEYBOARD = "P-001";
    private static final String PRODUCT_ID_MOUSE = "P-002";

    public static void main(String[] args) {
        var productRepo = new InMemoryProductRepository();
        var inventoryRepo = new InMemoryInventoryRepository();
        var orderRepo = new InMemoryOrderRepository();
        var email = new LogEmailSender();

        var inventory = new InventoryService(inventoryRepo, productRepo);
        var orders = new OrderService(productRepo, inventoryRepo, orderRepo, email);

        inventory.createProduct(PRODUCT_ID_KEYBOARD, "Keyboard");
        inventory.createProduct(PRODUCT_ID_MOUSE, "Mouse");

        inventory.addStock(new AddStockCommand(PRODUCT_ID_KEYBOARD, 10));
        inventory.addStock(new AddStockCommand(PRODUCT_ID_MOUSE, 5));

        var cmd = new CreateOrderCommand("O-1001", "customer@techstore.com",
                List.of(
                        new OrderLineDto(PRODUCT_ID_KEYBOARD, 3),
                        new OrderLineDto(PRODUCT_ID_MOUSE, 2)
                ));
        orders.placeOrder(cmd);

        var view = inventory.viewInventory();
        view.forEach(v -> log.info("{} -> {}", v.productId(), v.quantity()));
        log.info("Total units: {}", inventory.totalUnits());
    }
}
