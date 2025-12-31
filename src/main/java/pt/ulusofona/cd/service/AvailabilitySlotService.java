package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.OccupySeatsRequest;
import pt.ulusofona.cd.dto.ReleaseSeatsRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.exception.InvalidDataException;
import pt.ulusofona.cd.exception.NotFoundException;
import pt.ulusofona.cd.exception.SlotOverlapException;
import pt.ulusofona.cd.mapper.AvailabilitySlotMapper;
import pt.ulusofona.cd.model.AvailabilitySlot;
import pt.ulusofona.cd.repository.AvailabilitySlotRepository;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AvailabilitySlotService {
    private final AvailabilitySlotRepository availabilitySlotRepository;
    private final RestaurantRepository restaurantRepository;

    @Transactional
    public AvailabilitySlot createAvailabilitySlot(UUID restaurantId, AvailabilitySlotRequest request) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new NotFoundException("Restaurant not found with id: " + restaurantId);
        }
        validateSlotAvailability(
                restaurantId,
                request.getAvailableDate(),
                request.getStartTime(),
                request.getEndTime(),
                null
        );
        AvailabilitySlot availabilitySlot = AvailabilitySlotMapper.toEntity(restaurantId, request);
        availabilitySlot.setSeatsAvailable(request.getCapacity());
        return availabilitySlotRepository.save(availabilitySlot);
    }

    public AvailabilitySlot getAvailabilitySlotById(UUID restaurantId, UUID id) {
        return availabilitySlotRepository.findByIdAndRestaurantId(restaurantId, id)
                .orElseThrow(() -> new NotFoundException("AvailabilitySlot not found with id: " + id));
    }

    public List<AvailabilitySlot> getAllAvailabilitySlots(UUID restaurantId) {
        return availabilitySlotRepository.findAllByRestaurantId(restaurantId);
    }

    @Transactional
    public AvailabilitySlot updateAvailabilitySlot(UUID restaurantId, UUID id, AvailabilitySlotRequest availabilitySlotDetails) {
        AvailabilitySlot availabilitySlot = getAvailabilitySlotById(restaurantId,id);

        validateSlotAvailability(
                restaurantId,
                availabilitySlotDetails.getAvailableDate(),
                availabilitySlotDetails.getStartTime(),
                availabilitySlotDetails.getEndTime(),
                id
        );

        int currentlyOccupied = availabilitySlot.getCapacity() - availabilitySlot.getSeatsAvailable();

        if (availabilitySlotDetails.getCapacity() < currentlyOccupied) {
            throw new InvalidDataException("Cannot reduce capacity. " + currentlyOccupied + " seats are currently occupied.");
        }

        availabilitySlot.setAvailableDate(availabilitySlotDetails.getAvailableDate());
        availabilitySlot.setCapacity(availabilitySlotDetails.getCapacity());
        availabilitySlot.setSeatsAvailable(availabilitySlotDetails.getCapacity() - currentlyOccupied);
        availabilitySlot.setStartTime(availabilitySlotDetails.getStartTime());
        availabilitySlot.setEndTime(availabilitySlotDetails.getEndTime());

        return availabilitySlotRepository.save(availabilitySlot);
    }

    @Transactional
    public void deleteAvailabilitySlot(UUID restaurantId, UUID id) {
        AvailabilitySlot AvailabilitySlot = getAvailabilitySlotById(restaurantId, id);
        availabilitySlotRepository.delete(AvailabilitySlot);
    }

    public List<AvailabilitySlot> getAvailabilitySlotsByDateAndPartySize(UUID restaurantId, LocalDate date, int partySize) {
        List<AvailabilitySlot> slots = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndSeatsAvailableGreaterThanEqual(
                restaurantId,
                date,
                partySize
        );

        for (AvailabilitySlot slot : slots) {

            if (slot.getId() == null) {
                throw new NotFoundException("AvailabilitySlot not found with id: " + slot.getId());
            }
            if (partySize <= 0) {
                throw new InvalidDataException("Party size must be greater than zero");
            }
            if (slot.getCapacity() < partySize) {
                throw new InvalidDataException("Party size exceeds slot capacity");
            }
        }

        return slots;
    }

    @Transactional
    public AvailabilitySlot realiseSeats(UUID restaurantId, ReleaseSeatsRequest req) {
        AvailabilitySlot slot = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndStartTime(
                        restaurantId,
                        req.getDate(),
                        req.getStartTime())
                .orElseThrow(() -> new NotFoundException("Slot not found for the given date and time"));

        validateSlotAvailability(
                slot.getRestaurantId(),
                slot.getAvailableDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getId()
        );

        int newSeats = slot.getSeatsAvailable() + req.getSeatsToRelease();

        if (newSeats > slot.getCapacity()) {
            throw new InvalidDataException("Releasing more seats than capacity");
        }

        slot.setSeatsAvailable(newSeats);
        return availabilitySlotRepository.save(slot);
    }

    @Transactional
    public AvailabilitySlot occupySeats(UUID restaurantId, OccupySeatsRequest req) {
        AvailabilitySlot slot = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndStartTime(
                        restaurantId,
                        req.getDate(),
                        req.getStartTime())
                .orElseThrow(() -> new NotFoundException("Slot not found for the given date and time"));

        validateSlotAvailability(
                slot.getRestaurantId(),
                slot.getAvailableDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getId()
        );

        int newSeats = slot.getSeatsAvailable() - req.getSeatsToRelease();

        if (newSeats < 0) {
            throw new InvalidDataException("Not enough available seats to occupy");
        }

        slot.setSeatsAvailable(newSeats);
       return availabilitySlotRepository.save(slot);
    }

    private void validateSlotAvailability(UUID restaurantId, LocalDate date, LocalTime start, LocalTime end, UUID excludeSlotId) {

        if (!start.isBefore(end)) {
            throw new InvalidDataException("Start time must be before end time");
        }
        List<AvailabilitySlot> existingSlots = availabilitySlotRepository.findByRestaurantIdAndAvailableDate(
                restaurantId,
                date
        );

        for (AvailabilitySlot slot : existingSlots) {
            if (slot.getId().equals(excludeSlotId)) {
                continue;
            }
            if (isOverlapping(slot, start, end)) {
                throw new SlotOverlapException("Time overlap with existing slot: "
                        + slot.getStartTime() + " - " + slot.getEndTime());
            }
        }
    }

    private boolean isOverlapping(AvailabilitySlot existingSlot, LocalTime newStart, LocalTime newEnd) {
        return existingSlot.getStartTime().isBefore(newEnd) && existingSlot.getEndTime().isAfter(newStart);
    }

}
