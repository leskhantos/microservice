package com.example.orderservice.service;

import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.UpdateOrderRequest;

import java.io.IOException;
import java.util.List;

public interface IOrderService {

    List<OrderResponse> getAll();

    OrderResponse getById(Long id);

    OrderResponse createOrder(String idempotencyKey, CreateOrderRequest request) throws IOException;

    OrderResponse updateOrder(Long id, UpdateOrderRequest request);

    void cancelOrder(Long id);
}
