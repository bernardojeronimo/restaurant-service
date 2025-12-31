package pt.ulusofona.cd.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import pt.ulusofona.cd.model.ReservationItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationItemRepository extends JpaRepository<ReservationItem, UUID> {
    Optional<ReservationItem> findByReservationIdAndMenuItemId(UUID reservationId, UUID menuItemId);
    List<ReservationItem> findByReservationId(UUID reservationId);
}