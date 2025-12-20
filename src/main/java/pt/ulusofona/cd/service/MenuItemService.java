package pt.ulusofona.cd.service;

import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.exception.MenuItemNotFoundException;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.repository.MenuItemRepository;

import java.util.List;
import java.util.UUID;

public class MenuItemService {
    private final MenuItemRepository MenuItemRepository;

    @Transactional
    public MenuItem createMenuItem(MenuItemRequest request) {
        if (MenuItemRepository.findByEmail(request.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already exists" + request.getEmail());
        }
        MenuItem MenuItem = MenuItemMapper.toEntity(request);
        return MenuItemRepository.save(MenuItem);
    }

    public MenuItem getMenuItemById(UUID id) {
        return MenuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException("MenuItem not found with id: " + id));
    }

    public List<MenuItem> getAllMenuItems() {
        return MenuItemRepository.findAll();
    }

    @Transactional
    public MenuItem updateMenuItem(UUID id, MenuItemRequest MenuItemDetails) {
        MenuItem MenuItem = getMenuItemById(id);

        MenuItem.setMenuItemName(MenuItemDetails.getMenuItemName());
        MenuItem.setEmail(MenuItemDetails.getEmail());
        MenuItem.setAddress(MenuItemDetails.getAddress());
        MenuItem.setPhoneNumber(MenuItemDetails.getPhoneNumber());
        MenuItem.setTaxNumber(MenuItemDetails.getTaxNumber());
        MenuItem.setCountry(MenuItemDetails.getCountry());
        MenuItem.setCity(MenuItemDetails.getCity());

        return MenuItemRepository.save(MenuItem);
    }

    @Transactional
    public void deleteMenuItem(UUID id) {
        MenuItem MenuItem = getMenuItemById(id);
        MenuItemRepository.delete(MenuItem);
    }
}
