package com.example.Inventory.consumer;

import com.example.Inventory.dto.OrderEvent;
import com.example.Inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer {
    private final InventoryService inventoryService;
    @KafkaListener(
            topics = "order-events",
            groupId = "inventory-group"
    )
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Received order event from Kafka: {}", orderEvent);
        inventoryService.processOrderEvent(orderEvent);
    }
}