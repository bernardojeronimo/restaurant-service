package pt.ulusofona.cd.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

import java.util.UUID;

@Entity
@Table(name = "availability_slot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilitySlot {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;

    @NotNull(message = "Associated restaurant required")
    @Column(name = "restaurant_id", nullable = false, columnDefinition = "UUID")
    private UUID restaurantId;

    @NotNull(message = "Available date required")
    @Column(name = "dateAbl", nullable = false)
    private LocalDate availableDate;

    @NotNull(message = "Start date required")
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @NotNull(message = "End date required")
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Min(0)
    @NotNull(message = "Capacity required")
    @Column(nullable = false)
    private int capacity;

    @Min(0)
    @Column(name = "seats_available", nullable = false)
    private int seatsAvailable = capacity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}