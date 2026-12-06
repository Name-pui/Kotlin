package com.fly.flying.dto;

public class PilotDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String licenseNumber;
    private Integer flightHours;

    public PilotDTO() {}

    public PilotDTO(Long id, String firstName, String lastName, String licenseNumber, Integer flightHours) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.licenseNumber = licenseNumber;
        this.flightHours = flightHours;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public Integer getFlightHours() { return flightHours; }
    public void setFlightHours(Integer flightHours) { this.flightHours = flightHours; }
}