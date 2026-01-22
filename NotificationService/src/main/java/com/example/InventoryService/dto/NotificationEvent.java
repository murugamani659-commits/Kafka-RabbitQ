package com.example.InventoryService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent implements Serializable {
    private Long paymentId;
    private Long orderId;
    private String customerEmail;
    private BigDecimal amount;
    private String status;
    private String message;
}
