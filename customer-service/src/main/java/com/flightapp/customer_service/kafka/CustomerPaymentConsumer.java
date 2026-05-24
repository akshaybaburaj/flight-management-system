package com.flightapp.customer_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.flightapp.customer_service.event.PaymentEvent;
import com.flightapp.customer_service.service.CustomerService;

@Service
public class CustomerPaymentConsumer {

    @Autowired
    private CustomerService customerService;

    @KafkaListener(topics = "payment-success", groupId = "customer-group-v3")
    public void handleSuccess(PaymentEvent event, @Header(KafkaHeaders.OFFSET) long offset) { // to know the offset 
        System.out.println("OFFSET = " + offset);

        System.out.println("Payment SUCCESS for PNR: " + event.getPnr());

        customerService.updateStatus(event.getPnr(), "CONFIRMED");
    }

    @KafkaListener(topics = "payment-failed", groupId = "customer-group-v3")
    public void handleFailed(PaymentEvent event) {

        System.out.println("Payment FAILED for PNR: " + event.getPnr());

        customerService.updateStatus(event.getPnr(), "CANCELLED");
    }
}