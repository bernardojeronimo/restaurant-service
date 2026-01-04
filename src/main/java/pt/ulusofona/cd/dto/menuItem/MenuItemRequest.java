package pt.ulusofona.cd.dto.menuItem;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MenuItemRequest {

    @NotBlank(message = "Menu item name required")
    @Size(min = 3, max = 100)
    private String menuItemName;

    private String description;

    @NotNull(message = "Price required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be a positive number")
    private BigDecimal price;

}
