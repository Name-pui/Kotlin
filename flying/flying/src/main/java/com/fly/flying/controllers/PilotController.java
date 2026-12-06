package com.fly.flying.controllers;

import com.fly.flying.dto.PilotDTO;
import com.fly.flying.entity.Pilot;
import com.fly.flying.service.PilotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pilots")
public class PilotController {

    @Autowired
    private PilotService pilotService;

    @GetMapping
    public ResponseEntity<List<PilotDTO>> getAllPilots() {
        List<PilotDTO> dtos = pilotService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PilotDTO> getPilotById(@PathVariable Long id) {
        return pilotService.findById(id)
                .map(pilot -> ResponseEntity.ok(convertToDTO(pilot)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PilotDTO> createPilot(@RequestBody PilotDTO dto) {
        Pilot pilot = new Pilot(dto.getFirstName(), dto.getLastName(),
                dto.getLicenseNumber(), dto.getFlightHours());
        Pilot saved = pilotService.save(pilot);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePilot(@PathVariable Long id) {
        if (pilotService.findById(id).isPresent()) {
            pilotService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private PilotDTO convertToDTO(Pilot pilot) {
        return new PilotDTO(
                pilot.getId(),
                pilot.getFirstName(),
                pilot.getLastName(),
                pilot.getLicenseNumber(),
                pilot.getFlightHours()
        );
    }
}
