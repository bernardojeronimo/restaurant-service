package pt.ulusofona.cd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import pt.ulusofona.cd.dto.availabilitySlot.AvailabilitySlotDTO;

import java.util.List;

@FeignClient(name = "restaurant-service", url = "${restaurant.service.url}")
public interface RestaurantAvailabilityClient {
    @GetMapping("/api/restaurant/{id}/availability")
    List<AvailabilitySlotDTO> getAvailability(
            @PathVariable String id,
            @RequestParam String date,
            @RequestParam int partySize);
}