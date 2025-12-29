package pt.ulusofona.cd.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;
import pt.ulusofona.cd.dto.MessageEnvelope;
import pt.ulusofona.cd.dto.RestaurantNotifiedEventPayload;
import pt.ulusofona.cd.service.RestaurantService;
import pt.ulusofona.cd.util.MessageEnvelopeConverter;


@Slf4j
@Component
@RequiredArgsConstructor
public class RestaurantNotifiedEventConsumer {

    private final MessageEnvelopeConverter messageConverter;
    private final RestaurantService restaurantService;

    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 3000, multiplier = 2.0),
            dltTopicSuffix = ".DLT"
    )

    @KafkaListener(topics = "${notification.events.restaurant-notified-events}")

    public void onRestaurantNotifiedEvent(String rawMessage) {
        try {
            log.info("Received raw message: {}", rawMessage);

            MessageEnvelope<RestaurantNotifiedEventPayload> message =
                    messageConverter.convertFromJson(rawMessage, RestaurantNotifiedEventPayload.class);

            log.info("Processed message: {} from notification {}",
                    message.getEventType(), message.getPayload().getReservationId());
            log.info("Correlation ID: {}", message.getCorrelationId());
            log.info("Timestamp: {}", message.getOccurredAt());


        } catch (Exception e) {
            log.error("Error processing message: {}", rawMessage, e);
            throw e;
        }
    }

    @DltHandler
    public void handleDlt(String rawMessage) {
        try {
            log.error("Message moved to DLT: {}", rawMessage);

            try {
                MessageEnvelope<RestaurantNotifiedEventPayload> message =
                        messageConverter.convertFromJson(rawMessage, RestaurantNotifiedEventPayload.class);
                log.error("DLT - Reservation ID: {}", message.getPayload().getReservationId());
                log.error("DLT - Event Type: {}", message.getEventType());
            } catch (Exception e) {
                log.error("Could not extract reservationId from DLT message", e);
            }
        } catch (Exception e) {
            log.error("Error in DLT handler", e);
        }
    }
}
