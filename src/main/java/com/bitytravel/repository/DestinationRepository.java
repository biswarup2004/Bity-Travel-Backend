package com.bitytravel.repository;

import com.bitytravel.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {
    List<Destination> findByLocationContainingIgnoreCase(String location);
    List<Destination> findByPriceLessThanEqual(BigDecimal price);
    
    @Query("SELECT d FROM Destination d WHERE " +
           "(:location IS NULL OR LOWER(d.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:maxPrice IS NULL OR d.price <= :maxPrice)")
    List<Destination> searchDestinations(String location, BigDecimal maxPrice);
}
