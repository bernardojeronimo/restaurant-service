package pt.ulusofona.cd.dto.availabilitySlot;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
public class AvailabilitySlotRequest {

    @NotNull(message = "Available date required")
    private LocalDate availableDate;

    @NotNull(message = "Start date required")
    private LocalTime startTime;

    @NotNull(message = "End date required")
    private LocalTime endTime;

    @Min(value = 0, message = "Capacity must be greater then zero")
    @NotNull(message = "Capacity required")
    private int capacity;

    @Min(0)
    @NotNull(message = "Seats available required")
    private int seatsAvailable = capacity;

    @NotNull(message = "Associated restaurant ID required")
    private UUID restaurantId;
}
