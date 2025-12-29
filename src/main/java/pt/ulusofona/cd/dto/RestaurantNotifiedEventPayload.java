package pt.ulusofona.cd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantNotifiedEventPayload {

    private UUID notificationId;
    private UUID reservationId;
    private String originalEventType;
    private String recipient;
}