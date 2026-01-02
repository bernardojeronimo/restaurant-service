package pt.ulusofona.cd.dto.menuItem;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class MenuItemResponse {
    private UUID id;
    private UUID restaurantId;
    private String menuItemName;
    private String description;
    private BigDecimal price;
    private String currency;
    private boolean isActive;
}
