package pt.ulusofona.cd.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.ReleaseSeatsRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotResponse;
import pt.ulusofona.cd.mapper.AvailabilitySlotMapper;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.service.AvailabilitySlotService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/availability")
@RequiredArgsConstructor
public class AvailabilitySlotController {
    private final AvailabilitySlotService service;

    @PostMapping
    public ResponseEntity<AvailabilitySlotResponse> create(
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        AvailabilitySlot created = service.createAvailabilitySlot(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(AvailabilitySlotMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvailabilitySlotResponse> getById(@PathVariable UUID id) {
        AvailabilitySlot AvailabilitySlot = service.getAvailabilitySlotById(id);
        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(AvailabilitySlot));
    }

    @GetMapping
    public ResponseEntity<List<AvailabilitySlotResponse>> getAll() {
        List<AvailabilitySlot> AvailabilitySlots = service.getAllAvailabilitySlots();
        List<AvailabilitySlotResponse> responseList = AvailabilitySlots.stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AvailabilitySlotResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody AvailabilitySlotRequest request
    ) {
        AvailabilitySlot updated = service.updateAvailabilitySlot(id, request);
        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(updated));
    }

<<<<<<< HEAD
    @PostMapping("{id}/release")
    public ResponseEntity<AvailabilitySlotResponse> releaseSeats(@PathVariable UUID id,@RequestBody ReleaseSeatsRequest req) {
        service.realiseSeats(id,req);
        return ResponseEntity.ok(AvailabilitySlotMapper.toResponse(service.getAvailabilitySlotById(id)));
    }

=======
>>>>>>> afd03a09bb452e251f8398d35888a9c4a1cfb5bd
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteAvailabilitySlot(id);
        return ResponseEntity.noContent().build();
    }
}
