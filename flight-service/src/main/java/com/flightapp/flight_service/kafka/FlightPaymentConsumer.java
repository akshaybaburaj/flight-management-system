package com.flightapp.flight_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.flightapp.flight_service.entity.Passenger;
import com.flightapp.flight_service.event.PaymentEvent;
import com.flightapp.flight_service.repository.PassengerRepository;

@Service
public class FlightPaymentConsumer {

    @Autowired
    private PassengerRepository passengerRepository;

    @KafkaListener(topics = "payment-success", groupId = "flight-group-v2")
     public void handleSuccess(
            PaymentEvent event,
            @Header(KafkaHeaders.OFFSET) long offset) {

        System.out.println("OFFSET = " + offset);

        if ("SUCCESS".equalsIgnoreCase(event.getStatus())) {

            System.out.println("Add passenger for PNR: " + event.getPnr());

            // 🔥 SAVE TO DB
            Passenger passenger = new Passenger();

            passenger.setPnr(event.getPnr());

            passengerRepository.save(passenger);

            System.out.println("Saved in Flight DB");

        } else {
            System.out.println("Ignoring event with status: " + event.getStatus());
        }
    }
}