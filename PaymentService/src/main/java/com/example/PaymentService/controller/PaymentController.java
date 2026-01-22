package com.example.PaymentService.controller;


import com.example.PaymentService.model.Payment;
import com.example.PaymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;
    @PostMapping("/process")
    public ResponseEntity<Payment> processPayment(
            @RequestParam Long orderId,
            @RequestParam BigDecimal amount,
            @RequestParam String customerEmail,
            @RequestParam(defaultValue = "CREDIT_CARD") String paymentMethod) {
        Payment payment = paymentService.processPayment(orderId, amount, customerEmail,
                paymentMethod);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }
}