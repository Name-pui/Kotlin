package com.fly.flying.dto;

import java.time.LocalDateTime;

public class PermitDTO {
    private Long id;
    private String permitCode;
    private String permitType;
    private LocalDateTime issuedAt;
    private LocalDateTime expiresAt;
    private String status;
    private Long flightId;
    private String flightNumber;
    private Long pilotId;
    private String pilotFullName;

    public PermitDTO() {}

    public PermitDTO(Long id, String permitCode, String permitType, LocalDateTime issuedAt,
                     LocalDateTime expiresAt, String status, Long flightId, String flightNumber,
                     Long pilotId, String pilotFullName) {
        this.id = id;
        this.permitCode = permitCode;
        this.permitType = permitType;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
        this.status = status;
        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.pilotId = pilotId;
        this.pilotFullName = pilotFullName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPermitCode() { return permitCode; }
    public void setPermitCode(String permitCode) { this.permitCode = permitCode; }

    public String getPermitType() { return permitType; }
    public void setPermitType(String permitType) { this.permitType = permitType; }

    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setIssuedAt(LocalDateTime issuedAt) { this.issuedAt = issuedAt; }

    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public Long getPilotId() { return pilotId; }
    public void setPilotId(Long pilotId) { this.pilotId = pilotId; }

    public String getPilotFullName() { return pilotFullName; }
    public void setPilotFullName(String pilotFullName) { this.pilotFullName = pilotFullName; }
}