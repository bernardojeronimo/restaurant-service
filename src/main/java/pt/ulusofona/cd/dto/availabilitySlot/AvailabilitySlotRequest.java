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

    @NotNull(message = "Date must be in the format YYYY-MM-DD")
    private LocalDate availableDate;

    @NotNull(message = "Start time must be in the format HH:mm:ss")
    private LocalTime startTime;

    @NotNull(message = "Start time must be in the format HH:mm:ss")
    private LocalTime endTime;

    @Min(value = 1, message = "Capacity must be greater then zero")
    @NotNull(message = "Capacity required")
    private int capacity;
}
