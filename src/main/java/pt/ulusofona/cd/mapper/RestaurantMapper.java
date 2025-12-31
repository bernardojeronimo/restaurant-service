package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.dto.restaurant.RestaurantDTO;
import pt.ulusofona.cd.dto.restaurant.RestaurantRequest;
import pt.ulusofona.cd.dto.restaurant.RestaurantResponse;
import pt.ulusofona.cd.model.Restaurant;

public class RestaurantMapper {

    public static Restaurant toEntity(RestaurantRequest dto) {
        Restaurant s = new Restaurant();
        s.setRestaurantName(dto.getRestaurantName());
        s.setEmail(dto.getEmail());
        s.setAddress(dto.getAddress());
        s.setPhoneNumber(dto.getPhoneNumber());
        s.setTaxNumber(dto.getTaxNumber());
        s.setCountry(dto.getCountry());
        s.setCity(dto.getCity());
        s.setActive(true);
        return s;
    }

    public static RestaurantResponse toResponse(Restaurant entity) {
        RestaurantResponse r = new RestaurantResponse();
        r.setId(entity.getId());
        r.setRestaurantName(entity.getRestaurantName());
        r.setEmail(entity.getEmail());
        r.setAddress(entity.getAddress());
        r.setPhoneNumber(entity.getPhoneNumber());
        r.setTaxNumber(entity.getTaxNumber());
        r.setCountry(entity.getCountry());
        r.setCity(entity.getCity());
        r.setActive(entity.isActive());
        return r;
    }

    public static RestaurantDTO toDTO(Restaurant entity) {
        RestaurantDTO r = new RestaurantDTO();
        r.setRestaurantName(entity.getRestaurantName());
        r.setEmail(entity.getEmail());
        r.setAddress(entity.getAddress());
        r.setPhoneNumber(entity.getPhoneNumber());
        r.setTaxNumber(entity.getTaxNumber());
        r.setCountry(entity.getCountry());
        r.setCity(entity.getCity());
        r.setActive(entity.isActive());
        return r;
    }
}