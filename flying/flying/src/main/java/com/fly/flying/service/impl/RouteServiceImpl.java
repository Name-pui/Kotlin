package com.fly.flying.service.impl;

import com.fly.flying.entity.Route;
import com.fly.flying.repository.RouteRepository;
import com.fly.flying.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RouteServiceImpl implements RouteService {

    @Autowired
    private RouteRepository routeRepository;

    @Override
    public List<Route> findAll() { return routeRepository.findAll(); }

    @Override
    public Optional<Route> findById(Long id) { return routeRepository.findById(id); }

    @Override
    public Optional<Route> findByCode(String code) { return routeRepository.findByCode(code); }

    @Override
    public Route save(Route route) { return routeRepository.save(route); }

    @Override
    public void deleteById(Long id) { routeRepository.deleteById(id); }

    @Override
    public List<Route> findByOriginAirportAndDestinationAirport(String originAirport, String destinationAirport) {
        return routeRepository.findByOriginAirportAndDestinationAirport(originAirport, destinationAirport);
    }
}