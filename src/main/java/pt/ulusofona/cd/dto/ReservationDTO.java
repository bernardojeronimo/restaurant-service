package pt.ulusofona.cd.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private UUID id;

    @NotNull
    private UUID restaurantId;

    @NotNull
    private UUID availabilitySlotId;

    @NotBlank
    @Size(min = 2, max = 255)
    private String customerName;

    @NotBlank
    @Email
    private String customerEmail;

    @Min(1)
    private int seatsReserved;
}
