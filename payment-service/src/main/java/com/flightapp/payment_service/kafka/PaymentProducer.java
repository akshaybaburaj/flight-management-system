package com.flightapp.payment_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.flightapp.payment_service.event.PaymentEvent;

@Service
public class PaymentProducer {

//     @Autowired
// private KafkaTemplate<String, Object> kafkaTemplate;
@Autowired
private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void sendPaymentSuccess(PaymentEvent event) {

   kafkaTemplate.send("payment-success", event.getPnr(), event);
}

    public void sendPaymentFailed(PaymentEvent event) {

    kafkaTemplate.send(
        "payment-failed", event.getPnr(), event
    );
}
}