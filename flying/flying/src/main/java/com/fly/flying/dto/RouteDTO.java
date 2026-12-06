package com.fly.flying.dto;

public class RouteDTO {
    private Long id;
    private String code;
    private String originAirport;
    private String destinationAirport;
    private Integer distanceKm;

    public RouteDTO() {}

    public RouteDTO(Long id, String code, String originAirport, String destinationAirport, Integer distanceKm) {
        this.id = id;
        this.code = code;
        this.originAirport = originAirport;
        this.destinationAirport = destinationAirport;
        this.distanceKm = distanceKm;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getOriginAirport() { return originAirport; }
    public void setOriginAirport(String originAirport) { this.originAirport = originAirport; }

    public String getDestinationAirport() { return destinationAirport; }
    public void setDestinationAirport(String destinationAirport) { this.destinationAirport = destinationAirport; }

    public Integer getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Integer distanceKm) { this.distanceKm = distanceKm; }
}