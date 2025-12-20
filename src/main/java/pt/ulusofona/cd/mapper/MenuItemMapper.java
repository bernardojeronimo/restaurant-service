package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.MenuItemResponse;
import pt.ulusofona.cd.model.MenuItem;

public class MenuItemMapper {
    public static MenuItem toEntity(MenuItemRequest dto) {
        MenuItem s = new MenuItem();
        s.setRestaurantId(dto.getRestaurantId());
        s.setMenuName(dto.getMenuName());
        s.setDescription(dto.getDescription());
        s.setPrice(dto.getPrice());
        s.setCurrency(dto.getCurrency());
        s.setActive(dto.isActive());
        return s;
    }

    public static MenuItemResponse toResponse(MenuItem entity) {
        MenuItemResponse r = new MenuItemResponse();
        r.setId(entity.getId());
        r.setMenuName(entity.getMenuName());
        r.setDescription(entity.getDescription());
        r.setPrice(entity.getPrice());
        r.setCurrency(entity.getCurrency());
        r.setActive(entity.isActive());
        r.setRestaurantId(entity.getRestaurantId());
        return r;
    }
}
