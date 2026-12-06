package com.fly.flying.dto;

import java.time.LocalDateTime;

public class FlightDTO {
    private Long id;
    private String flightNumber;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;
    private Long routeId;
    private String routeCode;
    private Long pilotId;
    private String pilotFullName;

    public FlightDTO() {}

    public FlightDTO(Long id, String flightNumber, LocalDateTime departureTime,
                     LocalDateTime arrivalTime, String status, Long routeId,
                     String routeCode, Long pilotId, String pilotFullName) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
        this.routeId = routeId;
        this.routeCode = routeCode;
        this.pilotId = pilotId;
        this.pilotFullName = pilotFullName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getRouteId() { return routeId; }
    public void setRouteId(Long routeId) { this.routeId = routeId; }

    public String getRouteCode() { return routeCode; }
    public void setRouteCode(String routeCode) { this.routeCode = routeCode; }

    public Long getPilotId() { return pilotId; }
    public void setPilotId(Long pilotId) { this.pilotId = pilotId; }

    public String getPilotFullName() { return pilotFullName; }
    public void setPilotFullName(String pilotFullName) { this.pilotFullName = pilotFullName; }
}
