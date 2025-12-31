package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.OccupySeatsRequest;
import pt.ulusofona.cd.dto.ReleaseSeatsRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotResponse;
import pt.ulusofona.cd.mapper.AvailabilitySlotMapper;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.service.AvailabilitySlotService;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/restaurants/{id}/availability")
@RequiredArgsConstructor
public class AvailabilitySlotController {
    private final AvailabilitySlotService service;

    @PostMapping
    public ResponseEntity<AvailabilitySlotResponse> create(
            @PathVariable UUID restaurantId,
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        AvailabilitySlot created = service.createAvailabilitySlot(restaurantId,request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(AvailabilitySlotMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvailabilitySlotResponse> getById(@PathVariable UUID restaurantId, @PathVariable UUID id) {
        AvailabilitySlot AvailabilitySlot = service.getAvailabilitySlotById(restaurantId, id);
        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(AvailabilitySlot));
    }

    @GetMapping
    public ResponseEntity<List<AvailabilitySlotResponse>> getAll(@PathVariable UUID restaurantId) {
        List<AvailabilitySlot> AvailabilitySlots = service.getAllAvailabilitySlots(restaurantId);
        List<AvailabilitySlotResponse> responseList = AvailabilitySlots.stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<AvailabilitySlot>> getAvailability(@PathVariable UUID id, @RequestParam LocalDate date, @RequestParam int partySize){
        List<AvailabilitySlot> availability = service.getAvailabilitySlotsByDateAndPartySize(id, date, partySize);
        return ResponseEntity.ok(availability);
    }

    @PostMapping("/release")
    public ResponseEntity<AvailabilitySlotResponse> releaseSeats(@PathVariable UUID restaurantId, @Valid @RequestBody ReleaseSeatsRequest req) {
        AvailabilitySlot slot = service.realiseSeats(restaurantId,req);

        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(slot));
    }

    @PostMapping("/occupy")
    public ResponseEntity<AvailabilitySlotResponse>  occupySeats(@PathVariable UUID restaurantId, @Valid @RequestBody OccupySeatsRequest req) {
        AvailabilitySlot slot = service.occupySeats(restaurantId, req);

        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(slot));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AvailabilitySlotResponse> update(
            @PathVariable UUID restaurantId,
            @PathVariable UUID id,
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        AvailabilitySlot updated = service.updateAvailabilitySlot(restaurantId, id, request);
        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID restaurantId, @PathVariable UUID id) {
        service.deleteAvailabilitySlot(restaurantId,id);
        return ResponseEntity.noContent().build();
    }
}
