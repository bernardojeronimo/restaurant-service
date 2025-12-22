package pt.ulusofona.cd.repository;

import jakarta.validation.constraints.Min;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotDTO;
import pt.ulusofona.cd.model.AvailabilitySlot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AvailabilitySlotRepository extends JpaRepository<AvailabilitySlot, UUID> {
    List<AvailabilitySlotDTO> findByRestaurantIdAndAvailableDateAndSeatsAvailable(UUID restaurantId, LocalDate availableDate, int partySize);
    List<AvailabilitySlot> findByRestaurantIdAndAvailableDate(UUID restaurantId, LocalDate availableDate);
    Optional<AvailabilitySlot> findByRestaurantIdAndAvailableDateAndStartTime(UUID restaurantId, LocalDate availableDate, LocalTime startTime);
}