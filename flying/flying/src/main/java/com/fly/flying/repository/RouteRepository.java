package com.fly.flying.repository;

import com.fly.flying.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
    Optional<Route> findByCode(String code);
    boolean existsByCode(String code);
    List<Route> findByOriginAirportAndDestinationAirport(String originAirport, String destinationAirport);

    @Query("SELECT r FROM Route r WHERE r.distanceKm <= :maxDistance")
    List<Route> findShortOrMediumRoutes(@Param("maxDistance") Integer maxDistance);
}