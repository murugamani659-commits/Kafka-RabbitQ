package com.example.Inventory.service;


import com.example.Inventory.dto.OrderEvent;
import com.example.Inventory.model.Inventory;
import com.example.Inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    @Transactional
    public void processOrderEvent(OrderEvent orderEvent) {
        log.info("Processing order event: {}", orderEvent);
        Inventory inventory = inventoryRepository
                .findByProductName(orderEvent.getProductName())
                .orElseGet(() -> createNewInventory(orderEvent.getProductName()));
        if ("ORDER_CREATED".equals(orderEvent.getEventType())) {
            if (inventory.getAvailableQuantity() >= orderEvent.getQuantity()) {
                inventory.setAvailableQuantity(
                        inventory.getAvailableQuantity() - orderEvent.getQuantity()
                );
                inventory.setReservedQuantity(
                        inventory.getReservedQuantity() + orderEvent.getQuantity()
                );
                inventoryRepository.save(inventory);
                log.info("Inventory updated for product: {}", orderEvent.getProductName());
            } else {
                log.warn("Insufficient inventory for product: {}", orderEvent.getProductName());
            }
        }
    }
    private Inventory createNewInventory(String productName) {
        Inventory inventory = new Inventory();
        inventory.setProductName(productName);
        inventory.setAvailableQuantity(100); // Default stock
        inventory.setReservedQuantity(0);
        return inventoryRepository.save(inventory);
    }
}