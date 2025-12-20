package pt.ulusofona.cd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "restaurant-service", url = "${restaurant.service.url}")
public interface RestaurantCapacityClient {
    @PostMapping("/api/restaurant/{id}/availability/release")
    void releaseSeats(@PathVariable String id /*, @RequestBody  ReleaseSeatsRequest req */);
}