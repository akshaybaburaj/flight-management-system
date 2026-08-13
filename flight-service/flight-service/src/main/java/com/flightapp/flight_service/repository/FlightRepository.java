package com.flightapp.flight_service.repository;

import com.flightapp.flight_service.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Long> {
}