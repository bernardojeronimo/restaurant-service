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
    public MenuItem createMenuItem(MenuItemRequest request) {
        if (!restaurantRepository.existsById(request.getRestaurantId())) {
            throw new NotFoundException("Restaurant not found");
        }
        MenuItem menuItem = MenuItemMapper.toEntity(request);
        return menuItemRepository.save(menuItem);
    }

    public MenuItem getMenuItemById(UUID id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + id));
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    @Transactional
    public MenuItem updateMenuItem(UUID id, MenuItemRequest menuItemDetails) {
        MenuItem menuItem = getMenuItemById(id);

        menuItem.setMenuName(menuItemDetails.getMenuName());
        menuItem.setPrice(menuItemDetails.getPrice());
        menuItem.setCurrency(menuItemDetails.getCurrency());
        menuItem.setDescription(menuItemDetails.getDescription());

        return menuItemRepository.save(menuItem);
    }

    @Transactional
    public ReservationItemDTO reserveMenuItem(UUID restaurantId, ReserveMenuItemRequest request) {

        MenuItem item = menuItemRepository.findById(request.getMenuItemId())
                .orElseThrow(() -> new NotFoundException(
                        "MenuItem not found with ID: " + request.getMenuItemId()
                ));

        if (!item.getRestaurantId().equals(restaurantId)) {
            throw new InvalidDataException("MenuItem does not belong to this restaurant.");
        }

        // trocar feign client para obter reserva a partir do id do restaurante
        ReservationDTO reservation = reservationClient.getReservationById(request.getReservationId().toString());
        if (reservation == null) {
            throw new NotFoundException("Reservation not found with ID: " + request.getReservationId());
        }

        if (!item.isActive()) {
            throw new InvalidDataException("MenuItem is currently inactive.");
        }

        ReservationItem reservationItem = ReservationItemMapper.toEntity(request, item);

        reservationItemRepository.save(reservationItem);

        return ReservationItemMapper.toDTO(reservationItem);
    }


    public List<ReservationItemDTO> getAllReservationItems(UUID id) {
        List<ReservationItem> items = reservationItemRepository.findByReservationId(id);

        return items.stream().map(ReservationItemMapper::toDTO).toList();
    }

    @Transactional
    public void deleteMenuItem(UUID id) {
        MenuItem menuItem = getMenuItemById(id);
        menuItemRepository.delete(menuItem);
    }

    @Transactional
    public MenuItem activateMenuItem(UUID id) {
        MenuItem menuItem = getMenuItemById(id);
        menuItem.setActive(true);
        return menuItemRepository.save(menuItem);
    }

    @Transactional
    public MenuItem deactivateMenuItem(UUID id) {
        MenuItem menuItem = getMenuItemById(id);
        menuItem.setActive(false);
        return menuItemRepository.save(menuItem);
    }
}
