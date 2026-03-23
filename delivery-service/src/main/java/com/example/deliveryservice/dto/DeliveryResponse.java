package com.example.deliveryservice.dto;

import com.example.deliveryservice.model.DeliveryStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Delivery details")
public class DeliveryResponse {

    @Schema(description = "Delivery ID", example = "1")
    private Long id;

    @Schema(description = "Order identifier", example = "1")
    private Long orderId;

    @Schema(description = "Street address", example = "Lenina St. 42")
    private String street;

    @Schema(description = "City", example = "Moscow")
    private String city;

    @Schema(description = "ZIP code", example = "101000")
    private String zipCode;

    @Schema(description = "Courier identifier", example = "7")
    private Long courierId;

    @Schema(description = "Courier full name", example = "Ivan Ivanov")
    private String courierName;

    @Schema(description = "Courier phone number", example = "+79001234567")
    private String courierPhone;

    @Schema(description = "Current delivery status", example = "IN_TRANSIT")
    private DeliveryStatus status;

    @Schema(description = "Delivery creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Delivery last update timestamp")
    private LocalDateTime updatedAt;
}
