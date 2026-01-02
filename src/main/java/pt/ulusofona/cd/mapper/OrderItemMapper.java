package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.menuItem.MenuItemDTO;
import pt.ulusofona.cd.dto.orderItem.OrderItemRequest;
import pt.ulusofona.cd.dto.orderItem.OrderItemResponse;
import pt.ulusofona.cd.model.OrderItem;

import java.util.UUID;

public class OrderItemMapper {

    public static OrderItem toEntity(UUID reservationId,OrderItemRequest request, MenuItemDTO menuItem) {
        OrderItem entity = new OrderItem();
        entity.setReservationId(reservationId);
        entity.setMenuItemId(menuItem.getId());
        entity.setMenuItemName(menuItem.getMenuItemName());
        entity.setQuantity(request.getQuantity());
        entity.setUnitPrice(menuItem.getPrice());
        return entity;
    }

    public static OrderItemResponse toResponse(OrderItem entity) {
        OrderItemResponse response = new OrderItemResponse();
        response.setId(entity.getId());
        response.setMenuItemId(entity.getMenuItemId());
        response.setMenuItemName(entity.getMenuItemName());
        response.setQuantity(entity.getQuantity());
        response.setUnitPrice(entity.getUnitPrice());
        return response;
    }
}