package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.MenuItemResponse;
import pt.ulusofona.cd.model.MenuItem;

import java.util.UUID;

public class MenuItemMapper {
    public static MenuItem toEntity(UUID restaurantId,MenuItemRequest dto) {
        MenuItem s = new MenuItem();
        s.setRestaurantId(restaurantId);
        s.setMenuName(dto.getMenuName());
        s.setDescription(dto.getDescription());
        s.setPrice(dto.getPrice());
        s.setCurrency(dto.getCurrency());
        return s;
    }

    public static MenuItemResponse toResponse(MenuItem entity) {
        MenuItemResponse r = new MenuItemResponse();
        r.setId(entity.getId());
        r.setRestaurantId(entity.getRestaurantId());
        r.setMenuName(entity.getMenuName());
        r.setDescription(entity.getDescription());
        r.setPrice(entity.getPrice());
        r.setCurrency(entity.getCurrency());
        r.setActive(entity.isActive());
        return r;
    }
}
