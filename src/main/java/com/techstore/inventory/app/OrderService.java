package com.techstore.inventory.app;

import com.techstore.inventory.domain.*;
import com.techstore.inventory.dto.CreateOrderCommand;
import com.techstore.inventory.dto.OrderLineDto;
import com.techstore.inventory.port.EmailSender;
import com.techstore.inventory.port.InventoryRepository;
import com.techstore.inventory.port.OrderRepository;
import com.techstore.inventory.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;

public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;
    private final EmailSender emailSender;

    public OrderService(ProductRepository productRepository,
                        InventoryRepository inventoryRepository,
                        OrderRepository orderRepository,
                        EmailSender emailSender) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
        this.emailSender = emailSender;
    }

    public void placeOrder(CreateOrderCommand cmd) {
        // Validación de existencia y stock (pre-chequeo)
        for (OrderLineDto line : cmd.lines()) {
            productRepository.findById(line.productId())
                    .orElseThrow(() -> new NotFoundException("Product not found: " + line.productId()));
            var inv = inventoryRepository.findByProductId(line.productId())
                    .orElseThrow(() -> new NotFoundException("Inventory not found for: " + line.productId()));
            if (inv.quantity() < line.quantity()) {
                throw new InsufficientStockException("Insufficient stock for: " + line.productId());
            }
        }

        // Descuento de stock (secuencial y seguro)
        for (OrderLineDto line : cmd.lines()) {
            var inv = inventoryRepository.findByProductId(line.productId()).orElseThrow();
            try {
                inv.remove(line.quantity());
            } catch (IllegalStateException e) {
                throw new InsufficientStockException("Concurrent stock issue for: " + line.productId());
            }
            inventoryRepository.upsert(inv);
        }

        // Persistencia del pedido
        var order = new Order(
                cmd.orderId(),
                Instant.now(),
                cmd.lines().stream().map(l -> new OrderLine(l.productId(), l.quantity())).toList(),
                cmd.customerEmail()
        );
        orderRepository.save(order);

        // Notificación por email (puerto)
        emailSender.send(cmd.customerEmail(), "Order Confirmation " + order.id(),
                "Your order " + order.id() + " with " + order.totalQuantity() + " items has been created.");
        log.info("Order placed: {}", order.id());
    }
}
