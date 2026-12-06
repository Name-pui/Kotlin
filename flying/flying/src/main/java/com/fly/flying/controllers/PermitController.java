package com.fly.flying.controllers;

import com.fly.flying.dto.PermitDTO;
import com.fly.flying.entity.Permit;
import com.fly.flying.service.PermitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/permits")
public class PermitController {

    @Autowired
    private PermitService permitService;

    @GetMapping
    public ResponseEntity<List<PermitDTO>> getAllPermits() {
        List<PermitDTO> dtos = permitService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermitDTO> getPermitById(@PathVariable Long id) {
        return permitService.findById(id)
                .map(permit -> ResponseEntity.ok(convertToDTO(permit)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePermit(@PathVariable Long id) {
        if (permitService.findById(id).isPresent()) {
            permitService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private PermitDTO convertToDTO(Permit permit) {
        String flightNumber = permit.getFlight() != null ? permit.getFlight().getFlightNumber() : null;
        Long flightId = permit.getFlight() != null ? permit.getFlight().getId() : null;
        Long pilotId = permit.getPilot() != null ? permit.getPilot().getId() : null;
        String pilotName = permit.getPilot() != null
                ? permit.getPilot().getFirstName() + " " + permit.getPilot().getLastName()
                : null;

        return new PermitDTO(
                permit.getId(),
                permit.getPermitCode(),
                permit.getPermitType(),
                permit.getIssuedAt(),
                permit.getExpiresAt(),
                permit.getStatus() != null ? permit.getStatus().name() : null,
                flightId,
                flightNumber,
                pilotId,
                pilotName
        );
    }
}