package com.example.Order.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    @NotBlank(message = "Product name is required")
    private String productName;
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;
    @Email(message = "Invalid email format")
    @NotBlank(message = "Customer email is required")
    private String customerEmail;
}