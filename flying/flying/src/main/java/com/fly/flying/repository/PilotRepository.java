package com.fly.flying.repository;

import com.fly.flying.entity.Pilot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PilotRepository extends JpaRepository<Pilot, Long> {
    Optional<Pilot> findByLicenseNumber(String licenseNumber);
    boolean existsByLicenseNumber(String licenseNumber);
    List<Pilot> findByLastNameContainingIgnoreCase(String lastName);
    List<Pilot> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    @Query("SELECT p FROM Pilot p WHERE p.flightHours >= :minHours")
    List<Pilot> findExperiencedPilots(@Param("minHours") Integer minHours);
}