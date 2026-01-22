package com.example.Order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private Long orderId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
    private String customerEmail;
    private String eventType; // ORDER_CREATED, ORDER_CANCELLED
}
