package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.menuItem.MenuItemDTO;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.exception.InvalidDataException;
import pt.ulusofona.cd.exception.NotFoundException;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.repository.MenuItemRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;
    private final RestaurantService restaurantService;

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

        menuItem.setMenuItemName(menuItemDetails.getMenuItemName());
        menuItem.setPrice(menuItemDetails.getPrice());
        menuItem.setCurrency(menuItemDetails.getCurrency());
        menuItem.setDescription(menuItemDetails.getDescription());

        return menuItemRepository.save(menuItem);
    }

    public MenuItemDTO validateMenuItem(UUID restaurantId, UUID menuItemId) {
        MenuItem item = getMenuItemById(restaurantId,menuItemId);

        if (!item.getRestaurantId().equals(restaurantId)) {
            throw new InvalidDataException("MenuItem does not belong to this restaurant.");
        }

        if (!item.isActive()) {
            throw new InvalidDataException("MenuItem is currently inactive.");
        }

        return MenuItemMapper.toDTO(item);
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
