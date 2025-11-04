package com.techstore.inventory.app;

import com.techstore.inventory.domain.*;
import com.techstore.inventory.dto.AddStockCommand;
import com.techstore.inventory.dto.InventoryView;
import com.techstore.inventory.port.InventoryRepository;
import com.techstore.inventory.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    public InventoryService(InventoryRepository inventoryRepository, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    public void createProduct(String id, String name) {
        if (productRepository.existsById(id)) {
            throw new ValidationException("Product already exists: " + id);
        }
        productRepository.save(new Product(id, name));
        log.info("Product created: {}", id);
    }

    public void addStock(AddStockCommand cmd) {
        productRepository.findById(cmd.productId())
                .orElseThrow(() -> new NotFoundException("Product not found: " + cmd.productId()));
        var item = inventoryRepository.findByProductId(cmd.productId())
                .orElseGet(() -> new InventoryItem(cmd.productId(), 0));
        item.add(cmd.quantity());
        inventoryRepository.upsert(item);
        log.info("Stock added: {} -> {}", cmd.productId(), cmd.quantity());
    }

    public void removeStock(String productId, int quantity) {
        var item = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new NotFoundException("Inventory item not found: " + productId));
        try {
            item.remove(quantity);
        } catch (IllegalStateException e) {
            throw new InsufficientStockException("Not enough stock for " + productId);
        }
        inventoryRepository.upsert(item);
        log.info("Stock removed: {} -> {}", productId, quantity);
    }

    public List<InventoryView> viewInventory() {
        return inventoryRepository.findAll().stream()
                .map(i -> new InventoryView(i.productId(), i.quantity()))
                .toList();
    }

    public int totalUnits() {
        return inventoryRepository.findAll().stream().mapToInt(InventoryItem::quantity).sum();
    }
}
