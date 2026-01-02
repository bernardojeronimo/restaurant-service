package pt.ulusofona.cd.dto.restaurant;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDTO {


    private UUID id;

    @NotBlank(message = "Restaurant name is required")
    @Size(min = 3, max = 100, message = "Restaurant name must be between 3 and 100 characters")
    private String restaurantName;

    @NotBlank
    @Email
    @Size(max = 100)
    private String email;

    @NotBlank
    @Size(min = 10, max = 200)
    private String address;

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Phone number must be valid")
    private String phoneNumber;

    @Size(max = 20)
    private String taxNumber;

    @Size(max = 50)
    private String country;

    @Size(max = 50)
    private String city;

    @NotNull
    private boolean isActive;

}
