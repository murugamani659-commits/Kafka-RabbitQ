package com.example.InventoryService.consumer;


import com.example.InventoryService.dto.NotificationEvent;
import com.example.InventoryService.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {
    private final NotificationService notificationService;
    @RabbitListener(queues = "${rabbitmq.queue.notification}")
    public void consumeNotification(NotificationEvent event) {
        log.info("Received notification event from RabbitMQ: {}", event);
        notificationService.sendEmailNotification(event);
        notificationService.sendSmsNotification(event);
    }
}
