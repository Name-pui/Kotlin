package com.fly.flying.repository;

import com.fly.flying.entity.Flight;
import com.fly.flying.entity.FlightStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);
    List<Flight> findByRouteId(Long routeId);
    List<Flight> findByPilotId(Long pilotId);
    List<Flight> findByStatus(FlightStatus status);
    List<Flight> findByDepartureTimeAfter(LocalDateTime departureTime);

    @Query("SELECT f FROM Flight f WHERE f.route.code = :routeCode AND f.status = :status")
    List<Flight> findByRouteCodeAndStatus(@Param("routeCode") String routeCode,
                                          @Param("status") FlightStatus status);
}