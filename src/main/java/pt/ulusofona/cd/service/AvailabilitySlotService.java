package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.ReleaseSeatsRequest;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotDTO;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotRequest;
import pt.ulusofona.cd.exception.AvailabilitySlotNotFoundException;
import pt.ulusofona.cd.exception.InvalidSlotDataException;
import pt.ulusofona.cd.exception.RestaurantNotFoundException;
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
    public AvailabilitySlot createAvailabilitySlot(AvailabilitySlotRequest request) {
        if (!restaurantRepository.existsById(request.getRestaurantId())) {
            throw new RestaurantNotFoundException("Restaurant not found");
        }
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
    public AvailabilitySlot updateAvailabilitySlot(UUID id, AvailabilitySlotRequest availabilitySlotDetails) {
        AvailabilitySlot availabilitySlot = getAvailabilitySlotById(id);

        validateSlotAvailability(
                availabilitySlotDetails.getRestaurantId(),
                availabilitySlotDetails.getAvailableDate(),
                availabilitySlotDetails.getStartTime(),
                availabilitySlotDetails.getEndTime(),
                id
        );

        int currentlyOccupied = availabilitySlot.getCapacity() - availabilitySlot.getSeatsAvailable();

        if (availabilitySlotDetails.getCapacity() < currentlyOccupied) {
            throw new InvalidSlotDataException("Cannot reduce capacity. " + currentlyOccupied + " seats are currently occupied.");
        }

        availabilitySlot.setAvailableDate(availabilitySlotDetails.getAvailableDate());
        availabilitySlot.setCapacity(availabilitySlotDetails.getCapacity());
        availabilitySlot.setSeatsAvailable(availabilitySlotDetails.getSeatsAvailable());
        availabilitySlot.setStartTime(availabilitySlotDetails.getStartTime());
        availabilitySlot.setEndTime(availabilitySlotDetails.getEndTime());

        return availabilitySlotRepository.save(availabilitySlot);
    }

    @Transactional
    public void deleteAvailabilitySlot(UUID id) {
        AvailabilitySlot AvailabilitySlot = getAvailabilitySlotById(id);
        availabilitySlotRepository.delete(AvailabilitySlot);
    }

    public List<AvailabilitySlotDTO> getAvailabilitySlotsByDateAndPartySize(UUID restaurantId, LocalDate date, int partySize) {
        List<AvailabilitySlot> slots = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndSeatsAvailableGreaterThanEqual(
                restaurantId,
                date,
                partySize
        );

        for (AvailabilitySlot slot : slots) {

            if (slot.getId() == null) {
                throw new AvailabilitySlotNotFoundException("AvailabilitySlot not found with id: " + slot.getId());
            }
            if (partySize <= 0) {
                throw new InvalidSlotDataException("Party size must be greater than zero");
            }
            if (slot.getCapacity() < partySize) {
                throw new InvalidSlotDataException("Party size exceeds slot capacity");
            }
        }

        return slots.stream().map(AvailabilitySlotMapper::toDTO).toList();
    }

    @Transactional
    public void realiseSeats(UUID restaurantId, ReleaseSeatsRequest req) {
        AvailabilitySlot slot = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndStartTime(
                        restaurantId,
                        req.getDate(),
                        req.getStartTime())
                .orElseThrow(() -> new AvailabilitySlotNotFoundException("Slot not found for the given date and time"));

        validateSlotAvailability(
                slot.getRestaurantId(),
                slot.getAvailableDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getId()
        );

        int newSeats = slot.getSeatsAvailable() + req.getSeatsToRelease();

        if (newSeats > slot.getCapacity()) {
            throw new InvalidSlotDataException("Releasing more seats than capacity");
        }

        slot.setSeatsAvailable(newSeats);
        availabilitySlotRepository.save(slot);
    }

    @Transactional
    public void occupySeats(UUID restaurantId, ReleaseSeatsRequest req) {
        AvailabilitySlot slot = availabilitySlotRepository.findByRestaurantIdAndAvailableDateAndStartTime(
                        restaurantId,
                        req.getDate(),
                        req.getStartTime())
                .orElseThrow(() -> new AvailabilitySlotNotFoundException("Slot not found for the given date and time"));

        validateSlotAvailability(
                slot.getRestaurantId(),
                slot.getAvailableDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getId()
        );

        int newSeats = slot.getSeatsAvailable() - req.getSeatsToRelease();

        if (newSeats < 0) {
            throw new InvalidSlotDataException("Not enough available seats to occupy");
        }

        slot.setSeatsAvailable(newSeats);
        availabilitySlotRepository.save(slot);
    }

    private void validateSlotAvailability(UUID restaurantId, LocalDate date, LocalTime start, LocalTime end, UUID excludeSlotId) {

        if (!start.isBefore(end)) {
            throw new InvalidSlotDataException("Start time must be before end time");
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
