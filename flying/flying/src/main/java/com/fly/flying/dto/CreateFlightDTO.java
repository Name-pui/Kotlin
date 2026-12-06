package com.fly.flying.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class CreateFlightDTO {

    @NotBlank(message = "Номер рейса обязателен")
    private String flightNumber;

    @NotNull(message = "Время вылета обязательно")
    private LocalDateTime departureTime;

    @NotNull(message = "Время прилёта обязательно")
    private LocalDateTime arrivalTime;

    @NotBlank(message = "Статус рейса обязателен")
    private String status;

    @NotNull(message = "ID маршрута обязателен")
    private Long routeId;

    @NotNull(message = "ID пилота обязателен")
    private Long pilotId;

    public CreateFlightDTO() {}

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

    public Long getPilotId() { return pilotId; }
    public void setPilotId(Long pilotId) { this.pilotId = pilotId; }
}