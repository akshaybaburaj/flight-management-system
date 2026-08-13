package com.flightapp.customer_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.flightapp.customer_service.event.PaymentEvent;
import com.flightapp.customer_service.service.CustomerService;

@Service
public class CustomerPaymentConsumer {

    @Autowired
    private CustomerService customerService; // 🔥 ADD THIS

    @Autowired
private ObjectMapper objectMapper
;
    @KafkaListener(topics = "payment-success", groupId = "customer-group")
    public void handleSuccess(String message) throws Exception {

        System.out.println("Raw message: " + message);

    PaymentEvent event = objectMapper.readValue(message, PaymentEvent.class);

    System.out.println("Payment SUCCESS for PNR: " + event.getPnr());
       

         // ✅ Update status
        customerService.updateStatus(event.getPnr(), "CONFIRMED");
    }

    @KafkaListener(topics = "payment-failed", groupId = "customer-group")
    public void handleFailed(String message) throws Exception {

    PaymentEvent event = objectMapper.readValue(message, PaymentEvent.class);

    System.out.println("Payment FAILED for PNR: " + event.getPnr());
            customerService.updateStatus(event.getPnr(), "CANCELLED");
    }
}