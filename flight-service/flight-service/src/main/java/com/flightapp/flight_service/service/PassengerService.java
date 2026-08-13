package com.flightapp.flight_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flightapp.flight_service.entity.Passenger;
import com.flightapp.flight_service.event.PaymentEvent;
import com.flightapp.flight_service.repository.PassengerRepository;

@Service
public class PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

    public void addPassenger(PaymentEvent event) {

        Passenger passenger = new Passenger();

        passenger.setPnr(event.getPnr());
        passenger.setFirstName(event.getFirstName());
        passenger.setLastName(event.getLastName());
        passenger.setGender(event.getGender());
        passenger.setDateOfBirth(event.getDateOfBirth());
        passenger.setNationality(event.getNationality());
        passenger.setPassportNumber(event.getPassportNumber());
        passenger.setFlightNumber(event.getFlightNumber());
        passenger.setFlightDate(event.getFlightDate());

passengerRepository.save(passenger);
        passengerRepository.save(passenger);
    }
}