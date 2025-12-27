package pt.ulusofona.cd.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ulusofona.cd.dto.ReleaseSeatsRequest;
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

    private final RestaurantRepository restaurantRepository;
    private final AvailabilitySlotService availabilitySlotService;

    @Transactional
    public Restaurant createRestaurant(RestaurantRequest request) {
        if (restaurantRepository.findByEmail(request.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already exists" + request.getEmail());
        }
        Restaurant restaurant = RestaurantMapper.toEntity(request);
        return restaurantRepository.save(restaurant);
    }

    public Restaurant getRestaurantById(UUID id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException("Restaurant not found with id: " + id));
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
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

        return restaurantRepository.save(restaurant);
    }

    public void releaseSeats(UUID id, ReleaseSeatsRequest req) {
        Restaurant restaurant = getRestaurantById(id);
        if (!restaurant.isActive()) {
            throw new RestaurantNotFoundException("Restaurant must be active");
        }
        availabilitySlotService.realiseSeats(id,req);
    }

    public void occupySeats(UUID id, ReleaseSeatsRequest req) {
        Restaurant restaurant = getRestaurantById(id);
        if (!restaurant.isActive()) {
            throw new RestaurantNotFoundException("Restaurant must be active");
        }
        availabilitySlotService.occupySeats(id,req);
    }


    @Transactional
    public void deleteRestaurant(UUID id) {
        Restaurant Restaurant = getRestaurantById(id);
        restaurantRepository.delete(Restaurant);
    }
}