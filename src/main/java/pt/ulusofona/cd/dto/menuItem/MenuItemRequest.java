package pt.ulusofona.cd.dto.menuItem;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class MenuItemRequest {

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

    @NotNull(message = "Status required")
    private boolean isActive = true;
}
