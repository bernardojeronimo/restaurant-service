package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.orderItem.OrderItemRequest;
import pt.ulusofona.cd.dto.orderItem.OrderItemResponse;
import pt.ulusofona.cd.mapper.OrderItemMapper;
import pt.ulusofona.cd.mapper.RestaurantMapper;
import pt.ulusofona.cd.model.OrderItem;
import pt.ulusofona.cd.service.OrderItemService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{restaurantId}/reservations/{reservationId}/orders")
@RequiredArgsConstructor
public class OrderItemController {
    private final OrderItemService service;

    @PostMapping
    public ResponseEntity<OrderItemResponse> orderMenuItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId,
            @Valid @RequestBody OrderItemRequest request
    ) {
        OrderItem orderItem = service.orderItem(restaurantId,reservationId, request);
        return ResponseEntity.ok(OrderItemMapper.toResponse(orderItem));
    }

    @GetMapping
    public ResponseEntity<List<OrderItemResponse>> getOrderItems(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId) {
        List<OrderItem> items = service.getItemsByReservation(restaurantId, reservationId);
        return ResponseEntity.ok(items.stream()
                .map(OrderItemMapper::toResponse)
                .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponse> getById(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId,
            @PathVariable UUID id)
    {
        OrderItem item = service.getItemById(restaurantId, reservationId, id);
        return ResponseEntity.ok(OrderItemMapper.toResponse(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(
            @PathVariable UUID restaurantId,
            @PathVariable UUID reservationId,
            @PathVariable UUID id,
            @RequestParam(defaultValue = "1") int quantity
    ) {
        service.deleteOrderItem(restaurantId, reservationId, id, quantity);
        return ResponseEntity.noContent().build();
    }


}
