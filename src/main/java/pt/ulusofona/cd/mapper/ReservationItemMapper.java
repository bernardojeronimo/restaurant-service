package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.menuItem.reservationItem.ReserveMenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.reservationItem.ReservationItemDTO;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.ReservationItem;

public class ReservationItemMapper {

    public static ReservationItem toEntity(ReserveMenuItemRequest request, MenuItem menuItem) {
        ReservationItem entity = new ReservationItem();
        entity.setReservationId(request.getReservationId());
        entity.setMenuItemId(menuItem.getId());
        entity.setMenuItemName(menuItem.getMenuName());
        entity.setQuantity(request.getQuantity());
        entity.setUnitPrice(menuItem.getPrice());
        return entity;
    }

    public static ReservationItemDTO toDTO(ReservationItem entity) {
        ReservationItemDTO dto = new ReservationItemDTO();

        dto.setId(entity.getId());
        dto.setMenuItemId(entity.getMenuItemId());
        dto.setName(entity.getMenuItemName());
        dto.setQuantity(entity.getQuantity());
        dto.setUnitPrice(entity.getUnitPrice());

        return dto;
    }
}