package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotDTO;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotResponse;
import pt.ulusofona.cd.model.AvailabilitySlot;

public class AvailabilitySlotMapper {

    public static AvailabilitySlot toEntity(AvailabilitySlotRequest dto) {
        AvailabilitySlot s = new AvailabilitySlot();
        s.setAvailableDate(dto.getAvailableDate());
        s.setCapacity(dto.getCapacity());
        s.setSeatsAvailable(dto.getCapacity());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        s.setRestaurantId(dto.getRestaurantId());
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
        return r;
    }

    public static AvailabilitySlotDTO toDTO(AvailabilitySlot entity) {
        AvailabilitySlotDTO dto = new AvailabilitySlotDTO();
        dto.setId(entity.getId());
        dto.setAvailableDate(entity.getAvailableDate());
        dto.setCapacity(entity.getCapacity());
        dto.setSeatsAvailable(entity.getSeatsAvailable());
        dto.setStartTime(entity.getStartTime());
        dto.setEndTime(entity.getEndTime());
        dto.setRestaurantId(entity.getRestaurantId());
        return dto;
    }
}