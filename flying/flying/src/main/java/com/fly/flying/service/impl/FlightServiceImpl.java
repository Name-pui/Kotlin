package com.fly.flying.service.impl;

import com.fly.flying.dto.CreateFlightDTO;
import com.fly.flying.entity.Flight;
import com.fly.flying.entity.Pilot;
import com.fly.flying.entity.Route;
import com.fly.flying.repository.FlightRepository;
import com.fly.flying.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public List<Flight> findAll() {
        return flightRepository.findAll();
    }

    @Override
    public Optional<Flight> findById(Long id) {
        return flightRepository.findById(id);
    }

    @Override
    public Optional<Flight> findByFlightNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber);
    }

    @Override
    public Flight save(Flight flight) {
        return flightRepository.save(flight);
    }

    @Override
    public void deleteById(Long id) {
        flightRepository.deleteById(id);
    }

    @Override
    public List<Flight> findByRouteId(Long routeId) {
        return flightRepository.findByRouteId(routeId);
    }

    @Override
    public List<Flight> findByPilotId(Long pilotId) {
        return flightRepository.findByPilotId(pilotId);
    }

    public Flight createFlightWithRouteAndPilot(CreateFlightDTO dto, Route route, Pilot pilot) {
        Flight flight = new Flight();
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setArrivalTime(dto.getArrivalTime());
        flight.setRoute(route);
        flight.setPilot(pilot);
        return save(flight);
    }
}
