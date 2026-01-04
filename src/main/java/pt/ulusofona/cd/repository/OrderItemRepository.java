package pt.ulusofona.cd.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.model.OrderItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {
    Optional<OrderItem> findByReservationIdAndMenuItemId(UUID reservationId, UUID menuItemId);
    List<OrderItem> findByReservationId(UUID reservationId);
    Optional<OrderItem> findByIdAndReservationId(UUID id, UUID reservationId);
}