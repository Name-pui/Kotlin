package com.fly.flying.controller;

import com.fly.flying.entity.Flight;
import com.fly.flying.entity.FlightStatus;
import com.fly.flying.entity.Pilot;
import com.fly.flying.entity.Route;
import com.fly.flying.repository.FlightRepository;
import com.fly.flying.repository.PilotRepository;
import com.fly.flying.repository.RouteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class FlightControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private PilotRepository pilotRepository;

    private Flight savedFlight;

    @BeforeEach
    void setup() {
        Route route = routeRepository.save(new Route("TEST-1", "LED", "SVO", 635));
        Pilot pilot = pilotRepository.save(new Pilot("Тест", "Пилот", "LIC-9999", 1200));

        Flight flight = new Flight(
                "FL-TEST-1",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 11, 30),
                FlightStatus.SCHEDULED
        );
        flight.setRoute(route);
        flight.setPilot(pilot);
        savedFlight = flightRepository.save(flight);
    }

    @Test
    @WithMockUser(roles = "USER")
    void getAllFlights_ShouldReturnOkAndList() throws Exception {
        mockMvc.perform(get("/api/flights")
                        .with(user("dispatcher@flying.local").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getFlightById_WhenExists_ShouldReturnFlight() throws Exception {
        mockMvc.perform(get("/api/flights/{id}", savedFlight.getId())
                        .with(user("dispatcher@flying.local").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.flightNumber").value("FL-TEST-1"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void getFlightById_WhenNotExists_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/api/flights/999999")
                        .with(user("dispatcher@flying.local").roles("USER")))
                .andExpect(status().isNotFound());
    }
}