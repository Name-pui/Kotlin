package com.fly.flying.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "pilots")
public class Pilot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "license_number", nullable = false, unique = true)
    private String licenseNumber;

    @Column(name = "flight_hours", nullable = false)
    private Integer flightHours;

    @OneToMany(mappedBy = "pilot", cascade = CascadeType.ALL)
    private List<Flight> flights;

    @OneToMany(mappedBy = "pilot", cascade = CascadeType.ALL)
    private List<Permit> permits;

    public Pilot() {}

    public Pilot(String firstName, String lastName, String licenseNumber, Integer flightHours) {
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

    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }

    public List<Permit> getPermits() { return permits; }
    public void setPermits(List<Permit> permits) { this.permits = permits; }
}