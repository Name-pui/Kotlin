package com.fly.flying.config;

import com.fly.flying.entity.*;
import com.fly.flying.repository.FlightRepository;
import com.fly.flying.repository.PermitRepository;
import com.fly.flying.repository.PilotRepository;
import com.fly.flying.repository.RouteRepository;
import com.fly.flying.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private PilotRepository pilotRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private PermitRepository permitRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail("dispatcher@flying.local")) {
            User dispatcher = new User();
            dispatcher.setEmail("dispatcher@flying.local");
            dispatcher.setPassword(passwordEncoder.encode("password123"));
            dispatcher.setFirstName("Диспетчер");
            dispatcher.setLastName("Полётов");
            dispatcher.setCreatedAt(LocalDateTime.now());
            userRepository.save(dispatcher);
        }

        if (!userRepository.existsByEmail("pilot.user@flying.local")) {
            User pilotUser = new User();
            pilotUser.setEmail("pilot.user@flying.local");
            pilotUser.setPassword(passwordEncoder.encode("password123"));
            pilotUser.setFirstName("Иван");
            pilotUser.setLastName("Иванов");
            pilotUser.setCreatedAt(LocalDateTime.now());
            userRepository.save(pilotUser);
        }

        if (routeRepository.count() > 0) {
            return;
        }

        Route ledSvo = new Route("LED-SVO", "LED", "SVO", 635);
        Route svoAer = new Route("SVO-AER", "SVO", "AER", 1360);
        routeRepository.save(ledSvo);
        routeRepository.save(svoAer);

        Pilot ivanov = new Pilot("Иван", "Иванов", "LIC-1001", 4500);
        Pilot smirnova = new Pilot("Анна", "Смирнова", "LIC-1002", 2800);
        pilotRepository.save(ivanov);
        pilotRepository.save(smirnova);

        Flight flight1 = new Flight(
                "FL-201",
                LocalDateTime.of(2026, 12, 1, 9, 0),
                LocalDateTime.of(2026, 12, 1, 10, 25),
                FlightStatus.SCHEDULED
        );
        flight1.setRoute(ledSvo);
        flight1.setPilot(ivanov);

        Flight flight2 = new Flight(
                "FL-305",
                LocalDateTime.of(2026, 12, 2, 14, 15),
                LocalDateTime.of(2026, 12, 2, 16, 50),
                FlightStatus.SCHEDULED
        );
        flight2.setRoute(svoAer);
        flight2.setPilot(smirnova);

        flightRepository.save(flight1);
        flightRepository.save(flight2);

        Permit permit1 = new Permit(
                "PRM-9001",
                "DOMESTIC_OPS",
                LocalDateTime.of(2026, 11, 1, 12, 0),
                LocalDateTime.of(2027, 11, 1, 12, 0),
                PermitStatus.APPROVED
        );
        permit1.setFlight(flight1);
        permit1.setPilot(ivanov);

        Permit permit2 = new Permit(
                "PRM-9002",
                "NIGHT_OPS",
                LocalDateTime.of(2026, 11, 10, 12, 0),
                LocalDateTime.of(2027, 5, 10, 12, 0),
                PermitStatus.PENDING
        );
        permit2.setFlight(flight2);
        permit2.setPilot(smirnova);

        permitRepository.save(permit1);
        permitRepository.save(permit2);

        System.out.println("Тестовые данные по перелётам загружены успешно!");
    }
}