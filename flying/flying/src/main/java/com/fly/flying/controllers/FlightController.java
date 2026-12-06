package com.fly.flying.controllers;

import com.fly.flying.dto.CreateFlightDTO;
import com.fly.flying.dto.FlightDTO;
import com.fly.flying.entity.Flight;
import com.fly.flying.service.FlightService;
import com.fly.flying.service.PilotService;
import com.fly.flying.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private RouteService routeService;

    @Autowired
    private PilotService pilotService;

    // Получить все рейсы
    @GetMapping
    public ResponseEntity<List<FlightDTO>> getAllFlights() {
        List<FlightDTO> dtos = flightService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Получить рейс по ID
    @GetMapping("/{id}")
    public ResponseEntity<FlightDTO> getFlightById(@PathVariable Long id) {
        Optional<Flight> flight = flightService.findById(id);
        return flight.map(value -> ResponseEntity.ok(convertToDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Создать новый рейс
    @PostMapping
    public ResponseEntity<FlightDTO> createFlight(@Valid @RequestBody CreateFlightDTO dto) {
        try {
            Flight flight = convertToEntity(dto);
            Flight saved = flightService.save(flight);
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Обновить рейс
    @PutMapping("/{id}")
    public ResponseEntity<FlightDTO> updateFlight(@PathVariable Long id,
                                                  @Valid @RequestBody CreateFlightDTO dto) {
        Optional<Flight> existing = flightService.findById(id);
        if (existing.isPresent()) {
            try {
                Flight flight = convertToEntity(dto);
                flight.setId(id);
                Flight updated = flightService.save(flight);
                return ResponseEntity.ok(convertToDTO(updated));
            } catch (Exception e) {
                return ResponseEntity.badRequest().build();
            }
        }
        return ResponseEntity.notFound().build();
    }

    // Удалить рейс
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        if (flightService.findById(id).isPresent()) {
            flightService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Поиск рейсов по ID пилота
    @GetMapping("/by-pilot/{pilotId}")
    public ResponseEntity<List<FlightDTO>> getFlightsByPilot(@PathVariable Long pilotId) {
        List<FlightDTO> dtos = flightService.findByPilotId(pilotId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    private FlightDTO convertToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setArrivalTime(flight.getArrivalTime());
        dto.setStatus(flight.getStatus() != null ? flight.getStatus().name() : null);

        if (flight.getRoute() != null) {
            dto.setRouteId(flight.getRoute().getId());
            dto.setRouteCode(flight.getRoute().getCode());
        }
        if (flight.getPilot() != null) {
            dto.setPilotId(flight.getPilot().getId());
            dto.setPilotFullName(flight.getPilot().getFirstName() + " " + flight.getPilot().getLastName());
        }
        return dto;
    }

    private Flight convertToEntity(CreateFlightDTO dto) {
        Flight flight = new Flight();
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setArrivalTime(dto.getArrivalTime());
        flight.setRoute(routeService.findById(dto.getRouteId())
                .orElseThrow(() -> new IllegalArgumentException("Маршрут не найден")));
        flight.setPilot(pilotService.findById(dto.getPilotId())
                .orElseThrow(() -> new IllegalArgumentException("Пилот не найден")));
        return flight;
    }
}