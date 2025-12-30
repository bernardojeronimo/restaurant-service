package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.menuItem.MenuItemRequest;
import pt.ulusofona.cd.dto.menuItem.MenuItemResponse;
import pt.ulusofona.cd.mapper.MenuItemMapper;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.service.MenuItemService;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/menuItems")
@RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemService service;

    @PostMapping
    public ResponseEntity<MenuItemResponse> create(@Valid @RequestBody MenuItemRequest request) {
        MenuItem created = service.createMenuItem(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(MenuItemMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> getById(@PathVariable UUID id) {
        MenuItem menuItem = service.getMenuItemById(id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(menuItem));
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> getAll() {
        List<MenuItem> menuItems = service.getAllMenuItems();
        List<MenuItemResponse> responseList = menuItems.stream()
                .map(MenuItemMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> update(@PathVariable UUID id, @Valid @RequestBody MenuItemRequest request) {
        MenuItem updated = service.updateMenuItem(id, request);
        return ResponseEntity.ok(MenuItemMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<MenuItemResponse> activate(@PathVariable UUID id) {
        MenuItem activated = service.activateMenuItem(id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(activated));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<MenuItemResponse> deactivate(@PathVariable UUID id) {
        MenuItem deactivated = service.deactivateMenuItem(id);
        return ResponseEntity.ok(MenuItemMapper.toResponse(deactivated));
    }
}
