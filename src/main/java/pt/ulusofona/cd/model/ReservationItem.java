package pt.ulusofona.cd.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "reservation_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;

    @NotNull(message = "Associated reservation ID required")
    @Column(name = "reservation_id", nullable = false, columnDefinition = "UUID")
    private UUID reservationId;

    @NotNull(message = "Associated menu ID required")
    @Column(name = "menu_item_id", nullable = false, columnDefinition = "UUID")
    private UUID menuItemId;

    @NotBlank(message = "Item name required")
    @Size(min = 3, max = 100)
    @Column(name = "menu_item_name", nullable = false)
    private String menuItemName;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be a positive number")
    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @NotNull(message = "Quantity is required")
    @Min(1)
    @Column(name = "quantity", nullable = false)
    private int quantity;
}