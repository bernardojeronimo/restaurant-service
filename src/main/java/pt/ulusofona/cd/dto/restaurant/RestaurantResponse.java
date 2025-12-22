package pt.ulusofona.cd.dto.restaurant;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RestaurantResponse {
    private UUID id;
    private String restaurantName;
    private String email;
    private String address;
    private String phoneNumber;
    private String taxNumber;
    private String country;
    private String city;
    private boolean isActive;
}
