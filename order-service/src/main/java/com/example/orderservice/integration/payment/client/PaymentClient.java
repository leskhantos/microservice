package com.example.orderservice.integration.payment.client;

import com.example.orderservice.integration.payment.client.feign.IPaymentFeignClient;
import com.example.orderservice.integration.payment.dto.CreatePaymentRequest;
import com.example.orderservice.integration.payment.dto.PaymentResponse;
import com.fasterxml.jackson.databind.json.JsonMapper;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Optional;

@Component
public class PaymentClient {
    private final IPaymentFeignClient paymentFeignClient;
    private final JsonMapper mapper;

    public PaymentClient(IPaymentFeignClient paymentFeignClient, @Qualifier("feignJsonMapper") JsonMapper mapper) {
        this.paymentFeignClient = paymentFeignClient;
        this.mapper = mapper;
    }

    public PaymentResponse createPayment(CreatePaymentRequest paymentRequest) throws IOException {
        try {
            return paymentFeignClient.createPayment(paymentRequest);
        }catch (FeignException ex){
            return processException(ex);
        }
    }

    private PaymentResponse processException(FeignException ex) throws IOException {
        int status = ex.status();
        if (status < 0) {
            throw new RuntimeException("Can't create payment: connection failure");
        }
        
        HttpStatusCode statusCode = HttpStatusCode.valueOf(status);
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
