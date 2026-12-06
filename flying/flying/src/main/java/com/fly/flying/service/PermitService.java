package com.fly.flying.service;

import com.fly.flying.entity.Permit;
import java.util.List;
import java.util.Optional;

public interface PermitService {
    List<Permit> findAll();
    Optional<Permit> findById(Long id);
    Optional<Permit> findByPermitCode(String permitCode);
    Permit save(Permit permit);
    void deleteById(Long id);
    List<Permit> findByFlightId(Long flightId);
    List<Permit> findByPilotId(Long pilotId);
}
