package pt.ulusofona.cd.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "menu_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;

    @NotNull(message = "Associated restaurant ID required")
    @Column(name = "restaurant_id", nullable = false, columnDefinition = "UUID")
    private UUID restaurantId;

    @NotBlank(message = "Menu name required")
    @Size(min = 3, max = 100)
    @Column(name = "item_name", nullable = false, length = 100)
    private String menuItemName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Price required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be a positive number")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 3)
    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "EUR";

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;
}
