package com.flightapp.flight_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.flightapp.flight_service.service.PassengerService;

import com.flightapp.flight_service.event.PaymentEvent;

@Service
public class FlightPaymentConsumer {

    private final PassengerService passengerService;

    public FlightPaymentConsumer(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @KafkaListener(topics = "payment-success", groupId = "flight-group")
    public void handleSuccess(PaymentEvent event) {

        passengerService.addPassenger(event);

        System.out.println("Passenger added for PNR: " + event.getPnr());
    }
}