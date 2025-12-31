package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.client.ReservationClient;
import pt.ulusofona.cd.dto.ReservationDTO;
import pt.ulusofona.cd.dto.menuItem.reservationItem.ReserveMenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.reservationItem.ReservationItemDTO;
import pt.ulusofona.cd.exception.InvalidDataException;
import pt.ulusofona.cd.exception.NotFoundException;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.mapper.ReservationItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.ReservationItem;
import pt.ulusofona.cd.repository.MenuItemRepository;
import pt.ulusofona.cd.repository.ReservationItemRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final ReservationItemRepository reservationItemRepository;
    private final RestaurantRepository restaurantRepository;
    private final ReservationClient reservationClient;

    @Transactional
    public MenuItem createMenuItem(UUID restaurantId,MenuItemRequest request) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }
        MenuItem menuItem = MenuItemMapper.toEntity(restaurantId,request);
        return menuItemRepository.save(menuItem);
    }

    public MenuItem getMenuItemById(UUID restaurantId, UUID id) {
        return menuItemRepository.findByIdAndRestaurantId(id,restaurantId)
                .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + id));
    }

    public List<MenuItem> getAllMenuItems(UUID restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    @Transactional
    public MenuItem updateMenuItem(UUID restaurantId, UUID id, MenuItemRequest menuItemDetails) {
        MenuItem menuItem = getMenuItemById(restaurantId,id);

        menuItem.setMenuName(menuItemDetails.getMenuName());
        menuItem.setPrice(menuItemDetails.getPrice());
        menuItem.setCurrency(menuItemDetails.getCurrency());
        menuItem.setDescription(menuItemDetails.getDescription());

        return menuItemRepository.save(menuItem);
    }

    private MenuItem validateMenuItem(UUID restaurantId, UUID menuItemId) {
        MenuItem item = getMenuItemById(restaurantId,menuItemId);

        if (!item.getRestaurantId().equals(restaurantId)) {
            throw new InvalidDataException("MenuItem does not belong to this restaurant.");
        }

        if (!item.isActive()) {
            throw new InvalidDataException("MenuItem is currently inactive.");
        }

        return item;
    }

    private void validateReservation(UUID restaurantId, UUID reservationId) {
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
    public ReservationItemDTO reserveMenuItem(UUID restaurantId, ReserveMenuItemRequest request) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }

        // Validate menu item and reservation
        MenuItem item = validateMenuItem(restaurantId, request.getMenuItemId());
        validateReservation(restaurantId, request.getReservationId());

        ReservationItem existingItem = reservationItemRepository.findByReservationIdAndMenuItemId(
                request.getReservationId(),
                request.getMenuItemId()
        ).orElse(null);

        ReservationItem reservationItem;
        if (existingItem != null) {
            reservationItem = existingItem;
            reservationItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
        } else {
            reservationItem = ReservationItemMapper.toEntity(request, item);
        }

        reservationItemRepository.save(reservationItem);

        return ReservationItemMapper.toDTO(reservationItem);
    }


    public List<ReservationItemDTO> getAllReservationItems(UUID id) {
        if (!restaurantRepository.existsById(id)) {
            throw new NotFoundException("Restaurant not found with id: " + id);
        }


        List<ReservationItem> items = reservationItemRepository.findByReservationId(id);

        return items.stream().map(ReservationItemMapper::toDTO).toList();
    }

    @Transactional
    public void deleteMenuItem(UUID restaurantId, UUID id) {
        MenuItem menuItem = getMenuItemById(restaurantId,id);
        menuItemRepository.delete(menuItem);
    }

    @Transactional
    public MenuItem activateMenuItem(UUID restaurantId, UUID id) {
        MenuItem menuItem = getMenuItemById(restaurantId,id);
        menuItem.setActive(true);
        return menuItemRepository.save(menuItem);
    }

    @Transactional
    public MenuItem deactivateMenuItem(UUID restaurantId, UUID id) {
        MenuItem menuItem = getMenuItemById(restaurantId, id);
        menuItem.setActive(false);
        return menuItemRepository.save(menuItem);
    }
}
