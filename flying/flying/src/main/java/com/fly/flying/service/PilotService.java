package com.fly.flying.service;

import com.fly.flying.entity.Pilot;
import java.util.List;
import java.util.Optional;

public interface PilotService {
    List<Pilot> findAll();
    Optional<Pilot> findById(Long id);
    Optional<Pilot> findByLicenseNumber(String licenseNumber);
    Pilot save(Pilot pilot);
    void deleteById(Long id);
    List<Pilot> findByLastNameContaining(String lastName);
}