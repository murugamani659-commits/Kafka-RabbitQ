package com.example.PaymentService.service;


import com.example.PaymentService.dto.NotificationEvent;
import com.example.PaymentService.model.Payment;
import com.example.PaymentService.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final RabbitTemplate rabbitTemplate;
    @Value("${rabbitmq.exchange.notification}")
    private String notificationExchange;
    @Value("${rabbitmq.routing-key.notification}")
    private String notificationRoutingKey;
    @Transactional
    public Payment processPayment(Long orderId, BigDecimal amount, String customerEmail,
                                  String paymentMethod) {
        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setCustomerEmail(customerEmail);
        payment.setPaymentMethod(paymentMethod);
        // Simulate payment processing
        boolean paymentSuccess = processPaymentGateway(amount);
        if (paymentSuccess) {
            payment.setStatus(Payment.PaymentStatus.SUCCESS);
            log.info("Payment successful for order: {}", orderId);
        } else {
            payment.setStatus(Payment.PaymentStatus.FAILED);
            log.warn("Payment failed for order: {}", orderId);
        }
        Payment savedPayment = paymentRepository.save(payment);
        // Send notification via RabbitMQ
        sendNotification(savedPayment);
        return savedPayment;
    }
    private boolean processPaymentGateway(BigDecimal amount) {
        // Simulate payment gateway processing
        // In real scenario, integrate with Stripe, PayPal, etc.
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }
    private void sendNotification(Payment payment) {
        NotificationEvent event = new NotificationEvent(
                payment.getId(),
                payment.getOrderId(),
                payment.getCustomerEmail(),
                payment.getAmount(),
                payment.getStatus().name(),
                "Payment " + payment.getStatus().name().toLowerCase() + " for order #" +
                        payment.getOrderId()
        );
        rabbitTemplate.convertAndSend(notificationExchange, notificationRoutingKey, event);
        log.info("Notification event sent to RabbitMQ: {}", event);
    }
}