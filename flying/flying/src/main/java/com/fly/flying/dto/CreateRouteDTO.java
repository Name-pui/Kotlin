package com.fly.flying.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateRouteDTO {

    @NotBlank(message = "Код маршрута обязателен")
    private String code;

    @NotBlank(message = "Аэропорт вылета обязателен")
    private String originAirport;

    @NotBlank(message = "Аэропорт прилёта обязателен")
    private String destinationAirport;

    @NotNull(message = "Дистанция обязательна")
    @Positive(message = "Дистанция должна быть положительной")
    private Integer distanceKm;

    public CreateRouteDTO() {}

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getOriginAirport() { return originAirport; }
    public void setOriginAirport(String originAirport) { this.originAirport = originAirport; }

    public String getDestinationAirport() { return destinationAirport; }
    public void setDestinationAirport(String destinationAirport) { this.destinationAirport = destinationAirport; }

    public Integer getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Integer distanceKm) { this.distanceKm = distanceKm; }
}