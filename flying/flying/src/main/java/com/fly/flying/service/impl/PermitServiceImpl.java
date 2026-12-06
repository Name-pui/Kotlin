package com.fly.flying.service.impl;

import com.fly.flying.entity.Permit;
import com.fly.flying.repository.PermitRepository;
import com.fly.flying.service.PermitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PermitServiceImpl implements PermitService {

    @Autowired
    private PermitRepository permitRepository;

    @Override
    public List<Permit> findAll() { return permitRepository.findAll(); }

    @Override
    public Optional<Permit> findById(Long id) { return permitRepository.findById(id); }

    @Override
    public Optional<Permit> findByPermitCode(String permitCode) {
        return permitRepository.findByPermitCode(permitCode);
    }

    @Override
    public Permit save(Permit permit) { return permitRepository.save(permit); }

    @Override
    public void deleteById(Long id) { permitRepository.deleteById(id); }

    @Override
    public List<Permit> findByFlightId(Long flightId) { return permitRepository.findByFlightId(flightId); }

    @Override
    public List<Permit> findByPilotId(Long pilotId) { return permitRepository.findByPilotId(pilotId); }
}