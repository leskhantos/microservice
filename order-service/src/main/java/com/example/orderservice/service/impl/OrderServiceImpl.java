package com.example.orderservice.service.impl;

import com.example.orderservice.domain.Order;
import com.example.orderservice.domain.OrderStatus;
import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.UpdateOrderRequest;
import com.example.orderservice.integration.payment.client.PaymentClient;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.IOrderService;
import com.example.orderservice.integration.payment.dto.CreatePaymentRequest;
import com.example.orderservice.integration.payment.dto.PaymentResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {

    private final OrderRepository orderRepository;
    private final PaymentClient paymentClient;

    @Override
    public List<OrderResponse> getAll() {
        return orderRepository.findAll().stream()
                .map(order -> toResponse(order, false))
                .toList();
    }

    @Override
    public OrderResponse getById(Long id) {
        Order order = findOrThrow(id);
        return toResponse(order, false);
    }

    @Override
    @Transactional(rollbackOn = IOException.class)
    public OrderResponse createOrder(CreateOrderRequest request) throws IOException {
        String orderNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Order order = new Order(
                orderNumber,
                request.getCustomerId(),
                request.getProductCode(),
                request.getQuantity(),
                request.getPrice()
        );
        orderRepository.save(order);

        CreatePaymentRequest paymentRequest = new CreatePaymentRequest();
        paymentRequest.setOrderId(orderNumber);
        paymentRequest.setCustomerId(request.getCustomerId());
        paymentRequest.setAmount(request.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));

        PaymentResponse paymentResponse = paymentClient.createPayment(paymentRequest);

        boolean reserved = paymentResponse != null && paymentResponse.getStatus() != null;
        
        return toResponse(order, reserved);
    }

    @Override
    @Transactional
    public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {
        Order order = findOrThrow(id);
        OrderStatus requestedStatus = request.getStatus();
        
        switch (requestedStatus) {
            case CONFIRMED:
                order.confirm();
                break;
            case CANCELLED:
                order.cancel();
                break;
            case SHIPPED:
            case DELIVERED:
                if (order.getStatus() != OrderStatus.CONFIRMED && order.getStatus() != OrderStatus.SHIPPED) {
                    throw new IllegalStateException("Cannot transition to " + requestedStatus + " from " + order.getStatus());
                }
                order.setStatus(requestedStatus);
                break;
            default:
                throw new IllegalStateException("Invalid status transition to " + requestedStatus);
        }
        
        orderRepository.save(order);
        return toResponse(order, false);
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        Order order = findOrThrow(id);
        order.cancel();
        orderRepository.save(order);
    }

    private Order findOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));
    }

    private OrderResponse toResponse(Order order, boolean reserved) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerId(order.getCustomerId())
                .productCode(order.getProductCode())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus())
                .reserved(reserved)
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
}
