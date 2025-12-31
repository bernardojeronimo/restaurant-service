package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pt.ulusofona.cd.dto.restaurant.RestaurantRequest;
import pt.ulusofona.cd.dto.restaurant.RestaurantResponse;
import pt.ulusofona.cd.mapper.RestaurantMapper;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.service.AvailabilitySlotService;
import pt.ulusofona.cd.service.MenuItemService;
import pt.ulusofona.cd.service.RestaurantService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService service;
    private final AvailabilitySlotService availabilitySlotService;
    private final MenuItemService menuItemService;

    @PostMapping
    public ResponseEntity<RestaurantResponse> create(
            @Valid @RequestBody RestaurantRequest request
    ) {
        Restaurant created = service.createRestaurant(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(RestaurantMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponse> getById(@PathVariable UUID id) {
        Restaurant restaurant = service.getRestaurantById(id);
        return ResponseEntity.ok(RestaurantMapper.toResponse(restaurant));
    }

    @GetMapping
    public ResponseEntity<List<RestaurantResponse>> getAll() {
        List<Restaurant> restaurants = service.getAllRestaurants();
        List<RestaurantResponse> responseList = restaurants.stream()
                .map(RestaurantMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody RestaurantRequest request
    ) {
        Restaurant updated = service.updateRestaurant(id, request);
        return ResponseEntity.ok(RestaurantMapper.toResponse(updated));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<RestaurantResponse> activate(@PathVariable UUID id) {
        Restaurant activated = service.activateRestaurant(id);
        return ResponseEntity.ok(RestaurantMapper.toResponse(activated));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<RestaurantResponse> deactivate(@PathVariable UUID id) {
        Restaurant deactivated = service.deactivateRestaurant(id);
        return ResponseEntity.ok(RestaurantMapper.toResponse(deactivated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteRestaurant(id);
        return ResponseEntity.noContent().build();
    }
}