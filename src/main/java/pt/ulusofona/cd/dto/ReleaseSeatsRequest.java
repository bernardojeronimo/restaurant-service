package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class ReleaseSeatsRequest {

    @NotNull(message = "Date required")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date must be in the format YYYY-MM-DD")
    private LocalDate date;

    @NotNull(message = "Start time required")
    @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d):([0-5]\\d)$", message = "Start time must be in the format HH:mm:ss")
    private LocalTime startTime;

    @NotNull
    @Min(1)
    private int seatsToRelease;
}