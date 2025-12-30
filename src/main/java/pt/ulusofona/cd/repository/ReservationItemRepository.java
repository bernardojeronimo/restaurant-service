package pt.ulusofona.cd.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import pt.ulusofona.cd.model.ReservationItem;

import java.util.List;
import java.util.UUID;

public interface ReservationItemRepository extends JpaRepository<ReservationItem, UUID> {

    List<ReservationItem> findByReservationId(UUID reservationId);
}