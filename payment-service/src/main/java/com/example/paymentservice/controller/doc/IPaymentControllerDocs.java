package com.example.paymentservice.controller.doc;

import com.example.paymentservice.domain.PaymentStatus;
import com.example.paymentservice.dto.CreatePaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.dto.UpdatePaymentRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Tag(name = "Payments", description = "API для работы с платежами")
public interface IPaymentControllerDocs {

    @Operation(summary = "Создать новый платёж")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Платёж создан",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалидные данные запроса", content = @Content)
    })
    ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody CreatePaymentRequest request);

    @Operation(summary = "Получить все платежи")
    @ApiResponse(responseCode = "200", description = "Список платежей",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = PaymentResponse.class))))
    ResponseEntity<List<PaymentResponse>> getAllPayments();

    @Operation(summary = "Получить платёж по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж найден",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content)
    })
    ResponseEntity<PaymentResponse> getPaymentById(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id);

    @Operation(summary = "Получить платежи по ID заказа")
    @ApiResponse(responseCode = "200", description = "Список платежей заказа",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = PaymentResponse.class))))
    ResponseEntity<List<PaymentResponse>> getPaymentsByOrder(
            @Parameter(description = "ID заказа", example = "ORD-A1B2C3D4") @PathVariable String orderId);

    @Operation(summary = "Получить платежи по ID клиента")
    @ApiResponse(responseCode = "200", description = "Список платежей клиента",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = PaymentResponse.class))))
    ResponseEntity<List<PaymentResponse>> getPaymentsByCustomer(
            @Parameter(description = "ID клиента", example = "CUST-001") @PathVariable String customerId);

    @Operation(summary = "Получить платежи по статусу")
    @ApiResponse(responseCode = "200", description = "Список платежей с заданным статусом",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = PaymentResponse.class))))
    ResponseEntity<List<PaymentResponse>> getPaymentsByStatus(
            @Parameter(description = "Статус платежа", example = "COMPLETED") @PathVariable PaymentStatus status);

    @Operation(summary = "Обновить данные платежа")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж обновлён",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content)
    })
    ResponseEntity<PaymentResponse> updatePayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id,
            @RequestBody UpdatePaymentRequest request);

    @Operation(summary = "Перевести платёж в статус PROCESSING")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж обрабатывается",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content),
            @ApiResponse(responseCode = "409", description = "Недопустимый переход статуса", content = @Content)
    })
    ResponseEntity<PaymentResponse> processPayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id);

    @Operation(summary = "Завершить платёж (COMPLETED)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж завершён",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content),
            @ApiResponse(responseCode = "409", description = "Недопустимый переход статуса", content = @Content)
    })
    ResponseEntity<PaymentResponse> completePayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id);

    @Operation(summary = "Отметить платёж как неуспешный (FAILED)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж отклонён",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content)
    })
    ResponseEntity<PaymentResponse> failPayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Причина отказа",
                    content = @Content(schema = @Schema(example = "{\"reason\": \"Insufficient funds\"}")))
            @RequestBody Map<String, String> body);

    @Operation(summary = "Вернуть платёж (REFUNDED)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Платёж возвращён",
                    content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content),
            @ApiResponse(responseCode = "409", description = "Недопустимый переход статуса", content = @Content)
    })
    ResponseEntity<PaymentResponse> refundPayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id);

    @Operation(summary = "Удалить платёж")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Платёж удалён"),
            @ApiResponse(responseCode = "404", description = "Платёж не найден", content = @Content)
    })
    ResponseEntity<Void> deletePayment(
            @Parameter(description = "ID платежа", example = "1") @PathVariable Long id);
}
