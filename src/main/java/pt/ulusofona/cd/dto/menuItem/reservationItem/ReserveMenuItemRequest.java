package pt.ulusofona.cd.dto.menuItem.reservationItem;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ReserveMenuItemRequest{

    @NotNull(message = "MenuItem ID is required")
    private UUID menuItemId;

    @NotNull(message = "Reservation ID is required")
    private UUID reservationId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity = 1;
}