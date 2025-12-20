package pt.ulusofona.cd.dto.menuItem;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemDTO {

    private UUID id;

    @NotNull(message = "Associated restaurant ID required")
    private UUID restaurantId;

    @NotBlank(message = "Menu name required")
    @Size(min = 3, max = 100)
    private String menuName;

    private String description;

    @NotNull(message = "Price required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be a positive number")
    private BigDecimal price;

    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 3)
    private String currency = "EUR";

    private boolean isActive = true;
}
