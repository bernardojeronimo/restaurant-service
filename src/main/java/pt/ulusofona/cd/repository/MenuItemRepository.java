package pt.ulusofona.cd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.model.MenuItem;
import pt.ulusofona.cd.model.Restaurant;

import java.awt.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, UUID> {
    List<MenuItem> findByRestaurantId(UUID restaurantId);
    Optional<MenuItem> findByIdAndRestaurantId(UUID id, UUID restaurantId);
}
