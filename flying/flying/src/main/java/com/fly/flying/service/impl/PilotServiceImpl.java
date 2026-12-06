package com.fly.flying.service.impl;

import com.fly.flying.entity.Pilot;
import com.fly.flying.repository.PilotRepository;
import com.fly.flying.service.PilotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PilotServiceImpl implements PilotService {

    @Autowired
    private PilotRepository pilotRepository;

    @Override
    public List<Pilot> findAll() { return pilotRepository.findAll(); }

    @Override
    public Optional<Pilot> findById(Long id) { return pilotRepository.findById(id); }

    @Override
    public Optional<Pilot> findByLicenseNumber(String licenseNumber) {
        return pilotRepository.findByLicenseNumber(licenseNumber);
    }

    @Override
    public Pilot save(Pilot pilot) { return pilotRepository.save(pilot); }

    @Override
    public void deleteById(Long id) { pilotRepository.deleteById(id); }

    @Override
    public List<Pilot> findByLastNameContaining(String lastName) {
        return pilotRepository.findByLastNameContainingIgnoreCase(lastName);
    }
}