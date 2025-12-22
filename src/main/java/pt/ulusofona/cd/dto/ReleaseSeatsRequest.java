package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
public class ReleaseSeatsRequest {
    @NotNull
    private UUID slotId;

    @NotNull(message = "Date required")
    private LocalDate date;

    @NotNull(message = "Start time required")
    private LocalTime startTime;

    @NotNull
    @Min(1)
    private int seatsToRelease;
}