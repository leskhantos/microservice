package com.example.orderservice.integration.payment.client.feign;


import com.example.orderservice.integration.payment.dto.CreatePaymentRequest;
import com.example.orderservice.integration.payment.dto.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "payment-service", url = "http://localhost:8081/api/v1/payments")
public interface IPaymentFeignClient {
    @PostMapping
    PaymentResponse createPayment(
            @RequestHeader("X-Idempotency-Key") String idempotencyKey,
            @RequestBody CreatePaymentRequest paymentRequest
    );
}
