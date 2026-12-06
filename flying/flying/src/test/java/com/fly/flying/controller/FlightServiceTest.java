package com.fly.flying.controller;

import com.fly.flying.dto.CreateFlightDTO;
import com.fly.flying.entity.Flight;
import com.fly.flying.entity.FlightStatus;
import com.fly.flying.entity.Pilot;
import com.fly.flying.entity.Route;
import com.fly.flying.repository.FlightRepository;
import com.fly.flying.service.impl.FlightServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightServiceImpl flightService;

    private Route testRoute;
    private Pilot testPilot;
    private Flight testFlight;

    @BeforeEach
    void setup() {
        testRoute = new Route("LED-SVO", "LED", "SVO", 635);
        testRoute.setId(1L);

        testPilot = new Pilot("Иван", "Иванов", "LIC-1001", 4500);
        testPilot.setId(1L);

        testFlight = new Flight(
                "FL-201",
                LocalDateTime.of(2026, 12, 1, 9, 0),
                LocalDateTime.of(2026, 12, 1, 10, 25),
                FlightStatus.SCHEDULED
        );
        testFlight.setId(1L);
        testFlight.setRoute(testRoute);
        testFlight.setPilot(testPilot);
    }

    @Test
    void findAll_ShouldReturnAllFlights() {
        when(flightRepository.findAll()).thenReturn(List.of(testFlight));

        List<Flight> result = flightService.findAll();

        assertEquals(1, result.size());
        assertEquals("FL-201", result.get(0).getFlightNumber());
        verify(flightRepository).findAll();
    }

    @Test
    void findById_WhenExists_ShouldReturnFlight() {
        when(flightRepository.findById(1L)).thenReturn(Optional.of(testFlight));

        Optional<Flight> result = flightService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("FL-201", result.get().getFlightNumber());
        verify(flightRepository).findById(1L);
    }

    @Test
    void findById_WhenNotExists_ShouldReturnEmpty() {
        when(flightRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Flight> result = flightService.findById(999L);

        assertFalse(result.isPresent());
        verify(flightRepository).findById(999L);
    }

    @Test
    void save_ShouldReturnSavedFlight() {
        when(flightRepository.save(any(Flight.class))).thenReturn(testFlight);

        Flight saved = flightService.save(testFlight);

        assertEquals("FL-201", saved.getFlightNumber());
        verify(flightRepository).save(testFlight);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(flightRepository).deleteById(1L);

        flightService.deleteById(1L);

        verify(flightRepository).deleteById(1L);
    }

    @Test
    void createFlightWithRouteAndPilot_ShouldSetFieldsAndSave() {
        CreateFlightDTO dto = new CreateFlightDTO();
        dto.setFlightNumber("FL-505");
        dto.setDepartureTime(LocalDateTime.of(2026, 12, 5, 8, 0));
        dto.setArrivalTime(LocalDateTime.of(2026, 12, 5, 9, 30));
        dto.setRouteId(1L);
        dto.setPilotId(1L);

        when(flightRepository.save(any(Flight.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Flight created = flightService.createFlightWithRouteAndPilot(dto, testRoute, testPilot);

        assertEquals("FL-505", created.getFlightNumber());
        assertEquals(testRoute, created.getRoute());
        assertEquals(testPilot, created.getPilot());
        verify(flightRepository).save(any(Flight.class));
    }
}