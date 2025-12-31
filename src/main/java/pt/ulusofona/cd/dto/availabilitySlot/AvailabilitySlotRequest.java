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
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Available date must be in the format YYYY-MM-DD")
    private LocalDate availableDate;

    @NotNull(message = "Start date required")
    @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d):([0-5]\\d)$", message = "Start time must be in the format HH:mm:ss")
    private LocalTime startTime;

    @NotNull(message = "End date required")
    @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d):([0-5]\\d)$", message = "End time must be in the format HH:mm:ss")
    private LocalTime endTime;

    @Min(value = 0, message = "Capacity must be greater then zero")
    @NotNull(message = "Capacity required")
    private int capacity;
}
