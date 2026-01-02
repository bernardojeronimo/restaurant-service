package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotResponse;
import pt.ulusofona.cd.model.AvailabilitySlot;

import java.util.UUID;

public class AvailabilitySlotMapper {

    public static AvailabilitySlot toEntity(UUID restaurantId, AvailabilitySlotRequest dto) {
        AvailabilitySlot s = new AvailabilitySlot();
        s.setAvailableDate(dto.getAvailableDate());
        s.setCapacity(dto.getCapacity());
        s.setSeatsAvailable(dto.getCapacity());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        s.setRestaurantId(restaurantId);
        return s;
    }

    public static AvailabilitySlotResponse toResponse(AvailabilitySlot entity) {
        AvailabilitySlotResponse r = new AvailabilitySlotResponse();
        r.setId(entity.getId());
        r.setAvailableDate(entity.getAvailableDate());
        r.setCapacity(entity.getCapacity());
        r.setSeatsAvailable(entity.getSeatsAvailable());
        r.setStartTime(entity.getStartTime());
        r.setEndTime(entity.getEndTime());
        r.setRestaurantId(entity.getRestaurantId());
        r.setCreatedAt(entity.getCreatedAt());
        r.setUpdatedAt(entity.getUpdatedAt());
        return r;
    }
}