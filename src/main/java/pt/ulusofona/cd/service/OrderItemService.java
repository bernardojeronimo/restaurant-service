package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.client.ReservationClient;
import pt.ulusofona.cd.dto.ReservationDTO;
import pt.ulusofona.cd.dto.menuItem.MenuItemDTO;
import pt.ulusofona.cd.dto.orderItem.OrderItemRequest;
import pt.ulusofona.cd.exception.InvalidDataException;
import pt.ulusofona.cd.exception.NotFoundException;
import pt.ulusofona.cd.mapper.OrderItemMapper;
import pt.ulusofona.cd.model.OrderItem;
import pt.ulusofona.cd.repository.OrderItemRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final ReservationClient reservationClient;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemService menuItemService;

    public void validateReservation(UUID restaurantId, UUID reservationId) {
        ReservationDTO reservation;
        try {
            reservation = reservationClient.getReservationById(reservationId.toString());
        } catch (Exception e) {
            throw new NotFoundException("Reservation not found with ID: " + reservationId);
        }

        if (!reservation.getRestaurantId().equals(restaurantId)) {
            throw new InvalidDataException("This reservation belongs to another restaurant.");
        }
    }

    @Transactional
    public OrderItem orderItem(UUID restaurantId,UUID reservationId, OrderItemRequest request) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }

        // Validate menu item and reservation
        MenuItemDTO item = menuItemService.validateMenuItem(restaurantId, request.getMenuItemId());
        validateReservation(restaurantId, reservationId);

        OrderItem existingItem = orderItemRepository.findByReservationIdAndMenuItemId(
                reservationId,
                request.getMenuItemId()
        ).orElse(null);

        OrderItem reservationItem;
        if (existingItem != null) {
            reservationItem = existingItem;
            reservationItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
        } else {
            reservationItem = OrderItemMapper.toEntity(reservationId,request, item);
        }

        orderItemRepository.save(reservationItem);

        return orderItemRepository.save(reservationItem);
    }


    public List<OrderItem> getItemsByReservation(UUID restaurantId, UUID reservationId) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }

        return orderItemRepository.findByReservationId(reservationId);
    }

    public OrderItem getItemById(UUID restaurantId, UUID reservationId, UUID orderItemId) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }

        return orderItemRepository.findByIdAndReservationId(orderItemId, reservationId)
                .orElseThrow(() -> new NotFoundException(
                        "OrderItem not found with id: " + orderItemId + " for reservation: " + reservationId
                ));
    }

    @Transactional
    public void deleteOrderItem(UUID restaurantId, UUID reservationId, UUID orderItemId, int quantityToRemove) {

        if (quantityToRemove <= 0) {
            throw new InvalidDataException("quantity must be greater than 0");
        }

        validateReservation(restaurantId, reservationId);

        OrderItem item = getItemById(restaurantId, reservationId, orderItemId);

        int currentQty = item.getQuantity();

        if (quantityToRemove >= currentQty) {
            orderItemRepository.delete(item);
            return;
        }

        item.setQuantity(currentQty - quantityToRemove);
        orderItemRepository.save(item);
    }
}
