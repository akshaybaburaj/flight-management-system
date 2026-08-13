package com.flightapp.flight_service.event;

import java.time.LocalDate;

public class PaymentEvent {

private String firstName;
private String lastName;
private String gender;
private LocalDate dateOfBirth;
private String nationality;
private String passportNumber;
private String flightNumber;
private LocalDate flightDate;
private String pnr;
private String status;
public String getFirstName() {
    return firstName;
}
public void setFirstName(String firstName) {
    this.firstName = firstName;
}
public String getLastName() {
    return lastName;
}
public void setLastName(String lastName) {
    this.lastName = lastName;
}
public String getGender() {
    return gender;
}
public void setGender(String gender) {
    this.gender = gender;
}
public LocalDate getDateOfBirth() {
    return dateOfBirth;
}
public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
}
public String getNationality() {
    return nationality;
}
public void setNationality(String nationality) {
    this.nationality = nationality;
}
public String getPassportNumber() {
    return passportNumber;
}
public void setPassportNumber(String passportNumber) {
    this.passportNumber = passportNumber;
}
public String getFlightNumber() {
    return flightNumber;
}
public void setFlightNumber(String flightNumber) {
    this.flightNumber = flightNumber;
}
public LocalDate getFlightDate() {
    return flightDate;
}
public void setFlightDate(LocalDate flightDate) {
    this.flightDate = flightDate;
}
public String getPnr() {
    return pnr;
}
public void setPnr(String pnr) {
    this.pnr = pnr;
}
public String getStatus() {
    return status;
}
public void setStatus(String status) {
    this.status = status;
}
    
    // Generate getters and setters for all fields
}