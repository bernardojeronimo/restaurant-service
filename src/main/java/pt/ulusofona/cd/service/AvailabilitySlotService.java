package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.exception.AvailabilitySlotNotFoundException;
import pt.ulusofona.cd.mapper.AvailabilitySlotMapper;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.repository.AvailabilitySlotRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AvailabilitySlotService {
    private final AvailabilitySlotRepository availabilitySlotRepository;

    @Transactional
    public AvailabilitySlot createAvailabilitySlot(AvailabilitySlotRequest request) {
        validateSlotAvailability(
                request.getRestaurantId(),
                request.getAvailableDate(),
                request.getStartTime(),
                request.getEndTime(),
                null
        );
        AvailabilitySlot availabilitySlot = AvailabilitySlotMapper.toEntity(request);
        availabilitySlot.setSeatsAvailable(request.getCapacity());
        return availabilitySlotRepository.save(availabilitySlot);
    }

    public AvailabilitySlot getAvailabilitySlotById(UUID id) {
        return availabilitySlotRepository.findById(id)
                .orElseThrow(() -> new AvailabilitySlotNotFoundException("AvailabilitySlot not found with id: " + id));
    }

    public List<AvailabilitySlot> getAllAvailabilitySlots() {
        return availabilitySlotRepository.findAll();
    }

    @Transactional
    public AvailabilitySlot updateAvailabilitySlot(UUID id, AvailabilitySlotRequest AvailabilitySlotDetails) {
        AvailabilitySlot AvailabilitySlot = getAvailabilitySlotById(id);

        validateSlotAvailability(
                AvailabilitySlotDetails.getRestaurantId(),
                AvailabilitySlotDetails.getAvailableDate(),
                AvailabilitySlotDetails.getStartTime(),
                AvailabilitySlotDetails.getEndTime(),
                id
        );

        AvailabilitySlot.setAvailableDate(AvailabilitySlotDetails.getAvailableDate());
        AvailabilitySlot.setCapacity(AvailabilitySlotDetails.getCapacity());
        AvailabilitySlot.setSeatsAvailable(AvailabilitySlotDetails.getCapacity()); //verificar valor da variavel
        AvailabilitySlot.setStartTime(AvailabilitySlotDetails.getStartTime());
        AvailabilitySlot.setEndTime(AvailabilitySlotDetails.getEndTime());
        AvailabilitySlot.setRestaurantId(AvailabilitySlotDetails.getRestaurantId());

        return availabilitySlotRepository.save(AvailabilitySlot);
    }

    @Transactional
    public void deleteAvailabilitySlot(UUID id) {
        AvailabilitySlot AvailabilitySlot = getAvailabilitySlotById(id);
        availabilitySlotRepository.delete(AvailabilitySlot);
    }

    private void validateSlotAvailability(UUID restaurantId, LocalDate date, LocalTime start, LocalTime end, UUID excludeSlotId) {

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        List<AvailabilitySlot> existingSlots = availabilitySlotRepository.findByRestaurantIdAndAvailableDate(restaurantId, date);

        for (AvailabilitySlot slot : existingSlots) {
            if (slot.getId().equals(excludeSlotId)) {
                continue;
            }
            if (isOverlapping(slot, start, end)) {
                throw new IllegalArgumentException("Time overlap with existing slot: "
                        + slot.getStartTime() + " - " + slot.getEndTime());
            }
        }
    }

    private boolean isOverlapping(AvailabilitySlot existingSlot, LocalTime newStart, LocalTime newEnd) {
        return existingSlot.getStartTime().isBefore(newEnd) && existingSlot.getEndTime().isAfter(newStart);
    }

}
