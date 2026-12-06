package com.fly.flying.repository;

import com.fly.flying.entity.Permit;
import com.fly.flying.entity.PermitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PermitRepository extends JpaRepository<Permit, Long> {
    Optional<Permit> findByPermitCode(String permitCode);
    List<Permit> findByFlightId(Long flightId);
    List<Permit> findByPilotId(Long pilotId);
    List<Permit> findByStatus(PermitStatus status);

    @Query("SELECT p FROM Permit p WHERE p.expiresAt < :currentDate AND p.status = 'APPROVED'")
    List<Permit> findExpiredApprovedPermits(@Param("currentDate") LocalDateTime currentDate);
}