package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.MenuItemResponse;
import pt.ulusofona.cd.dto.menuItem.reservationItem.ReservationItemDTO;
import pt.ulusofona.cd.dto.menuItem.reservationItem.ReserveMenuItemRequest;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.service.MenuItemService;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{id}/menu-items")
@RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemService service;

    @PostMapping
    public ResponseEntity<MenuItemResponse> create(@PathVariable UUID restaurantId,@Valid @RequestBody MenuItemRequest request) {
        MenuItem created = service.createMenuItem(restaurantId,request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(MenuItemMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> getById(@PathVariable UUID restaurantId,  @PathVariable UUID id) {
        MenuItem menuItem = service.getMenuItemById(restaurantId, id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(menuItem));
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> getAll(@PathVariable UUID restaurantId) {
        List<MenuItem> menuItems = service.getAllMenuItems(restaurantId);
        List<MenuItemResponse> responseList = menuItems.stream()
                .map(MenuItemMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> update(@PathVariable UUID restaurantId, @PathVariable UUID id, @Valid @RequestBody MenuItemRequest request) {
        MenuItem updated = service.updateMenuItem(id,restaurantId,request);
        return ResponseEntity.ok(MenuItemMapper.toResponse(updated));
    }

    @PostMapping("/reserve")
    public ResponseEntity<ReservationItemDTO> reserveMenuItem(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody ReserveMenuItemRequest request
    ) {
        ReservationItemDTO reservationItemDTO = service.reserveMenuItem(restaurantId, request);
        return ResponseEntity.ok(reservationItemDTO);
    }

    @GetMapping("/reserved")
    public ResponseEntity<List<ReservationItemDTO>> getReservationItems(@PathVariable UUID restaurantId) {
        List<ReservationItemDTO> items = service.getAllReservationItems(restaurantId);
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID restaurantId,@PathVariable UUID id) {
        service.deleteMenuItem(restaurantId,id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<MenuItemResponse> activate(@PathVariable UUID restaurantId, @PathVariable UUID id) {
        MenuItem activated = service.activateMenuItem(restaurantId,id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(activated));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<MenuItemResponse> deactivate(@PathVariable UUID restaurantId, @PathVariable UUID id) {
        MenuItem deactivated = service.deactivateMenuItem(restaurantId, id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(deactivated));
    }
}
