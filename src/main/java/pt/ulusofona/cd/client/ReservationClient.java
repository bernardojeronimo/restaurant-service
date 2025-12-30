package pt.ulusofona.cd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pt.ulusofona.cd.dto.ReservationDTO;


@FeignClient(name = "reservation-client", url = "http://reservation-service:8081")
public interface ReservationClient {
    @GetMapping("/api/v1/reservations/{id}")
    ReservationDTO getReservationById(@PathVariable("id") String id);
}