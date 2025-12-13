package pt.ulusofona.cd.mapper;

import pt.ulusofona.cd.model.Restaurant;

public class RestaurantMapper {

    public static Restaurant toEntity() {
        Restaurant s = new Restaurant();
        return s;
    }

  /*  public static RestaurantResponse toResponse(Restaurant entity) {
        RestaurantResponse r = new RestaurantResponse();
        r.setId(entity.getId());
        r.setCompanyName(entity.getCompanyName());
        r.setEmail(entity.getEmail());
        r.setAddress(entity.getAddress());
        r.setPhoneNumber(entity.getPhoneNumber());
        r.setContactPerson(entity.getContactPerson());
        r.setTaxNumber(entity.getTaxNumber());
        r.setCountry(entity.getCountry());
        r.setCity(entity.getCity());
        r.setEstablishedDate(entity.getEstablishedDate());
        r.setActive(entity.isActive());
        return r;
    }*/
}