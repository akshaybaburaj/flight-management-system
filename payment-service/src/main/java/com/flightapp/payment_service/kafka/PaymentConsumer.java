package com.flightapp.payment_service.kafka;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.flightapp.payment_service.event.BookingEvent;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


@Service
public class PaymentConsumer {

    public static final Map<String, BookingEvent> bookingCache = new ConcurrentHashMap<>();

    private final ObjectMapper objectMapper = new ObjectMapper()
      .registerModule(new JavaTimeModule());

    @KafkaListener(topics = "booking-created", groupId = "payment-group")
    public void consume(String message) throws Exception {

        BookingEvent event = objectMapper.readValue(message, BookingEvent.class);

        bookingCache.put(event.getPnr(), event);

        System.out.println("Booking stored for PNR: " + event.getPnr());
    }
}