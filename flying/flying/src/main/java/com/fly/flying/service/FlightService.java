package com.fly.flying.service;

import com.fly.flying.entity.Flight;
import java.util.List;
import java.util.Optional;

public interface FlightService {
    List<Flight> findAll();
    Optional<Flight> findById(Long id);
    Optional<Flight> findByFlightNumber(String flightNumber);
    Flight save(Flight flight);
    void deleteById(Long id);
    List<Flight> findByRouteId(Long routeId);
    List<Flight> findByPilotId(Long pilotId);
}