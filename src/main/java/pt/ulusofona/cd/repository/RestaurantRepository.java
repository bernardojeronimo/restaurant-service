package pt.ulusofona.cd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.model.Restaurant;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, UUID> {
    Optional<Restaurant> findByEmail(String email);
    List<Restaurant> findByIsActiveTrue();
    List<Restaurant> findByCountry(String country);
    List<Restaurant> findByCompanyNameContainingIgnoreCase(String companyName);

}