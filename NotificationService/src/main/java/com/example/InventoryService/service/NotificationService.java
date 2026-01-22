package com.example.InventoryService.service;

import com.example.InventoryService.dto.NotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
@Service
@Slf4j
public class NotificationService {
    public void sendEmailNotification(NotificationEvent event) {
        // In real scenario, integrate with SendGrid, AWS SES, etc.
        log.info("===========================================");
        log.info("EMAIL NOTIFICATION");
        log.info("To: {}", event.getCustomerEmail());
        log.info("Subject: Order #{} Payment Update", event.getOrderId());
        log.info("Message: {}", event.getMessage());
        log.info("Payment ID: {}", event.getPaymentId());
        log.info("Amount: ${}", event.getAmount());
        log.info("Status: {}", event.getStatus());
        log.info("===========================================");
    }
    public void sendSmsNotification(NotificationEvent event) {
        // In real scenario, integrate with Twilio, AWS SNS, etc.
        log.info(" SMS: Payment {} for Order #{}", event.getStatus(), event.getOrderId());
    }
}