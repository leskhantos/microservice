package com.example.orderservice.dto;

import com.example.orderservice.domain.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Request to update an existing order")
public class UpdateOrderRequest {

    @NotNull(message = "Status is required")
    @Schema(description = "New order status", example = "CONFIRMED", allowableValues = {"CONFIRMED", "SHIPPED", "DELIVERED", "CANCELLED"})
    private OrderStatus status;
}
