package com.example.orderservice.dto;

import com.example.orderservice.domain.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Order details")
public class OrderResponse {

    @Schema(description = "Order ID", example = "1")
    private Long id;

    @Schema(description = "Unique order number", example = "ORD-A1B2C3D4")
    private String orderNumber;

    @Schema(description = "Customer identifier", example = "CUST-001")
    private String customerId;

    @Schema(description = "Product code", example = "PROD-123")
    private String productCode;

    @Schema(description = "Quantity of items", example = "2")
    private int quantity;

    @Schema(description = "Price per unit", example = "99.99")
    private BigDecimal price;

    @Schema(description = "Current order status", example = "CONFIRMED")
    private OrderStatus status;

    @Schema(description = "Whether the payment was reserved successfully", example = "true")
    private boolean reserved;

    @Schema(description = "Order creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Order last update timestamp")
    private LocalDateTime updatedAt;
}
