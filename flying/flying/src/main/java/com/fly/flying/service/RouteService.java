package com.fly.flying.service;

import com.fly.flying.entity.Route;
import java.util.List;
import java.util.Optional;

public interface RouteService {
    List<Route> findAll();
    Optional<Route> findById(Long id);
    Optional<Route> findByCode(String code);
    Route save(Route route);
    void deleteById(Long id);
    List<Route> findByOriginAirportAndDestinationAirport(String originAirport, String destinationAirport);
}
