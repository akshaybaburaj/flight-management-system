package com.flightapp.flight_service.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PASSENGERS")
public class Passenger {

    @Id
    private String pnr;

    private String firstName;
    private String lastName;
    private String gender;

    private LocalDate dateOfBirth;

    private String nationality;
    private String passportNumber;

    private String flightNumber;
    private LocalDate flightDate;

    // ==========================
    // Getters
    // ==========================

    public String getPnr() {
        return pnr;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public LocalDate getFlightDate() {
        return flightDate;
    }

    // ==========================
    // Setters
    // ==========================

    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setFlightDate(LocalDate flightDate) {
        this.flightDate = flightDate;
    }
}