package com.example.orderservice.dto;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateOrderRequest {

    private String customerId;

    private String productCode;

    private int quantity;


    private BigDecimal price;
}
