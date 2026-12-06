package com.fly.flying.controllers;

import com.fly.flying.dto.CreateRouteDTO;
import com.fly.flying.dto.RouteDTO;
import com.fly.flying.entity.Route;
import com.fly.flying.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public ResponseEntity<List<RouteDTO>> getAllRoutes() {
        List<RouteDTO> dtos = routeService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteDTO> getRouteById(@PathVariable Long id) {
        return routeService.findById(id)
                .map(route -> ResponseEntity.ok(convertToDTO(route)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RouteDTO> createRoute(@Valid @RequestBody CreateRouteDTO dto) {
        Route route = new Route(dto.getCode(), dto.getOriginAirport(),
                dto.getDestinationAirport(), dto.getDistanceKm());
        Route saved = routeService.save(route);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {
        if (routeService.findById(id).isPresent()) {
            routeService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private RouteDTO convertToDTO(Route route) {
        return new RouteDTO(
                route.getId(),
                route.getCode(),
                route.getOriginAirport(),
                route.getDestinationAirport(),
                route.getDistanceKm()
        );
    }
}