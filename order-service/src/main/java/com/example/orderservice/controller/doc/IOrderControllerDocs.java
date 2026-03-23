package com.example.orderservice.controller.doc;

import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.UpdateOrderRequest;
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
import org.springframework.web.bind.annotation.RequestHeader;

import java.io.IOException;
import java.util.List;

@Tag(name = "Orders", description = "API для работы с заказами")
public interface IOrderControllerDocs {

    @Operation(summary = "Получить все заказы")
    @ApiResponse(responseCode = "200", description = "Список заказов",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = OrderResponse.class))))
    ResponseEntity<List<OrderResponse>> getAll();

    @Operation(summary = "Получить заказ по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Заказ найден",
                    content = @Content(schema = @Schema(implementation = OrderResponse.class))),
            @ApiResponse(responseCode = "404", description = "Заказ не найден", content = @Content)
    })
    ResponseEntity<OrderResponse> getById(
            @Parameter(description = "ID заказа", example = "1") @PathVariable Long id);

    @Operation(summary = "Создать новый заказ")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Заказ создан",
                    content = @Content(schema = @Schema(implementation = OrderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалидные данные запроса", content = @Content),
            @ApiResponse(responseCode = "409", description = "Запрос уже обрабатывается", content = @Content)
    })
    ResponseEntity<OrderResponse> create(
            @Parameter(description = "Ключ идемпотентности", required = true)
            @RequestHeader("X-Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody CreateOrderRequest request) throws IOException;

    @Operation(summary = "Обновить статус заказа")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Заказ обновлён",
                    content = @Content(schema = @Schema(implementation = OrderResponse.class))),
            @ApiResponse(responseCode = "404", description = "Заказ не найден", content = @Content),
            @ApiResponse(responseCode = "400", description = "Невалидные данные запроса", content = @Content)
    })
    ResponseEntity<OrderResponse> update(
            @Parameter(description = "ID заказа", example = "1") @PathVariable Long id,
            @Valid @RequestBody UpdateOrderRequest request);

    @Operation(summary = "Отменить заказ")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Заказ отменён"),
            @ApiResponse(responseCode = "404", description = "Заказ не найден", content = @Content),
            @ApiResponse(responseCode = "409", description = "Нельзя отменить доставленный заказ", content = @Content)
    })
    ResponseEntity<Void> cancel(
            @Parameter(description = "ID заказа", example = "1") @PathVariable Long id);
}
