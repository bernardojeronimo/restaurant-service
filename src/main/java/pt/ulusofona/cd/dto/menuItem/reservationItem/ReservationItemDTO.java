package pt.ulusofona.cd.dto.menuItem.reservationItem;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ReservationItemDTO {
    private UUID id;
    private UUID menuItemId;
    private String name;
    private int quantity;
    private BigDecimal unitPrice;
}