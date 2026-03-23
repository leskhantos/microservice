package com.example.deliveryservice.controller.doc;

import com.example.deliveryservice.dto.DeliveryRequest;
import com.example.deliveryservice.dto.DeliveryResponse;
import com.example.deliveryservice.model.DeliveryStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Tag(name = "Deliveries", description = "API для работы с доставками")
public interface IDeliveryControllerDocs {

    @Operation(summary = "Создать доставку")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Доставка создана",
                    content = @Content(schema = @Schema(implementation = DeliveryResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалидные данные запроса", content = @Content)
    })
    ResponseEntity<DeliveryResponse> create(@RequestBody DeliveryRequest request);

    @Operation(summary = "Получить все доставки")
    @ApiResponse(responseCode = "200", description = "Список доставок",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = DeliveryResponse.class))))
    ResponseEntity<List<DeliveryResponse>> getAll();

    @Operation(summary = "Получить доставку по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Доставка найдена",
                    content = @Content(schema = @Schema(implementation = DeliveryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Доставка не найдена", content = @Content)
    })
    ResponseEntity<DeliveryResponse> getById(
            @Parameter(description = "ID доставки", example = "1") @PathVariable Long id);

    @Operation(summary = "Получить доставки по ID заказа")
    @ApiResponse(responseCode = "200", description = "Список доставок заказа",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = DeliveryResponse.class))))
    ResponseEntity<List<DeliveryResponse>> getByOrderId(
            @Parameter(description = "ID заказа", example = "1") @PathVariable Long orderId);

    @Operation(summary = "Получить доставки по статусу")
    @ApiResponse(responseCode = "200", description = "Список доставок с заданным статусом",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = DeliveryResponse.class))))
    ResponseEntity<List<DeliveryResponse>> getByStatus(
            @Parameter(description = "Статус доставки", example = "IN_TRANSIT") @RequestParam DeliveryStatus status);

    @Operation(summary = "Обновить данные доставки")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Доставка обновлена",
                    content = @Content(schema = @Schema(implementation = DeliveryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Доставка не найдена", content = @Content)
    })
    ResponseEntity<DeliveryResponse> update(
            @Parameter(description = "ID доставки", example = "1") @PathVariable Long id,
            @RequestBody DeliveryRequest request);

    @Operation(summary = "Обновить статус доставки")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Статус обновлён",
                    content = @Content(schema = @Schema(implementation = DeliveryResponse.class))),
            @ApiResponse(responseCode = "404", description = "Доставка не найдена", content = @Content),
            @ApiResponse(responseCode = "400", description = "Неизвестный статус", content = @Content)
    })
    ResponseEntity<DeliveryResponse> updateStatus(
            @Parameter(description = "ID доставки", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Новый статус доставки",
                    content = @Content(schema = @Schema(example = "{\"status\": \"IN_TRANSIT\"}")))
            @RequestBody Map<String, String> body);

    @Operation(summary = "Удалить доставку")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Доставка удалена"),
            @ApiResponse(responseCode = "404", description = "Доставка не найдена", content = @Content)
    })
    ResponseEntity<Void> delete(
            @Parameter(description = "ID доставки", example = "1") @PathVariable Long id);
}
