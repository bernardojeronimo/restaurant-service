package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.restaurant.RestaurantRequest;
import pt.ulusofona.cd.exception.RestaurantNotFoundException;
import pt.ulusofona.cd.mapper.RestaurantMapper;
import pt.ulusofona.cd.model.Restaurant;
import pt.ulusofona.cd.repository.RestaurantRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository RestaurantRepository;

    @Transactional
    public Restaurant createRestaurant(RestaurantRequest request) {
        if (RestaurantRepository.findByEmail(request.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already exists" + request.getEmail());
        }
        Restaurant Restaurant = RestaurantMapper.toEntity(request);
        return RestaurantRepository.save(Restaurant);
    }

    public Restaurant getRestaurantById(UUID id) {
        return RestaurantRepository.findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException("Restaurant not found with id: " + id));
    }

    public List<Restaurant> getAllRestaurants() {
        return RestaurantRepository.findAll();
    }

    @Transactional
    public Restaurant updateRestaurant(UUID id, RestaurantRequest RestaurantDetails) {
        Restaurant restaurant = getRestaurantById(id);

        restaurant.setRestaurantName(RestaurantDetails.getRestaurantName());
        restaurant.setEmail(RestaurantDetails.getEmail());
        restaurant.setAddress(RestaurantDetails.getAddress());
        restaurant.setPhoneNumber(RestaurantDetails.getPhoneNumber());
        restaurant.setTaxNumber(RestaurantDetails.getTaxNumber());
        restaurant.setCountry(RestaurantDetails.getCountry());
        restaurant.setCity(RestaurantDetails.getCity());

        return RestaurantRepository.save(restaurant);
    }


    @Transactional
    public void deleteRestaurant(UUID id) {
        Restaurant Restaurant = getRestaurantById(id);
        RestaurantRepository.delete(Restaurant);
    }
}