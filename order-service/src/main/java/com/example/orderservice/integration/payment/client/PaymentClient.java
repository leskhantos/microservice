package com.example.orderservice.integration.payment.client;

import com.example.orderservice.integration.payment.client.feign.IPaymentFeignClient;
import com.example.orderservice.integration.payment.dto.CreatePaymentRequest;
import com.example.orderservice.integration.payment.dto.PaymentResponse;
import com.fasterxml.jackson.databind.json.JsonMapper;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class PaymentClient {
    private final IPaymentFeignClient paymentFeignClient;
    private final JsonMapper mapper;

    public PaymentResponse createPayment(String idempotencyKey, CreatePaymentRequest paymentRequest) throws IOException {
        try {
            return paymentFeignClient.createPayment(idempotencyKey, paymentRequest);
        } catch (FeignException ex) {
            return processException(ex);
        }
    }

    private PaymentResponse processException(FeignException ex) throws IOException {
        HttpStatusCode statusCode = HttpStatusCode.valueOf(ex.status());
        Optional<ByteBuffer> bodyOptional = ex.responseBody();

        if (isAcceptable(statusCode) && bodyOptional.isPresent()){
            return getResponse(bodyOptional.get());
        }else {
            throw new RuntimeException("Can't create payment");
        }
    }

    private PaymentResponse getResponse(ByteBuffer byteBuffer) throws IOException {
        return mapper.readValue(byteBuffer.array(), PaymentResponse.class);
    }

    private boolean isAcceptable(HttpStatusCode statusCode) {
        return statusCode.is2xxSuccessful() || statusCode.isSameCodeAs(HttpStatus.CONFLICT);
    }
}
