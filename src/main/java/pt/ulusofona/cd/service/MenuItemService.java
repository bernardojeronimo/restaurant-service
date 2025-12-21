package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.exception.MenuItemNotFoundException;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.Restaurant;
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
    public MenuItem createMenuItem(MenuItemRequest request) {
        if (request.getRestaurantId() != null) {
            try {
                Restaurant restaurant = restaurantService.getRestaurantById(request.getRestaurantId());
                if (restaurantRepository.findByEmail(restaurant.getEmail()).isPresent()){
                    throw new IllegalArgumentException("Email already exists: " + restaurant.getEmail());
                }
            } catch (Exception e) {
                System.out.println(e);
                throw new IllegalArgumentException("Invalid restaurant ID: " + request.getRestaurantId());
            }
        }
        MenuItem menuItem = MenuItemMapper.toEntity(request);
        return menuItemRepository.save(menuItem);
    }

    public MenuItem getMenuItemById(UUID id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException("MenuItem not found with id: " + id));
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    @Transactional
    public MenuItem updateMenuItem(UUID id, MenuItemRequest menuItemDetails) {
        MenuItem menuItem = getMenuItemById(id);

        return menuItemRepository.save(menuItem);
    }

    @Transactional
    public void deleteMenuItem(UUID id) {
        MenuItem menuItem = getMenuItemById(id);
        menuItemRepository.delete(menuItem);
    }
}
