// package com.flightapp.payment_service.kafka;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.kafka.annotation.KafkaListener;
// import org.springframework.stereotype.Service;

// import com.fasterxml.jackson.databind.ObjectMapper;
// import com.flightapp.payment_service.event.BookingEvent;
// import com.flightapp.payment_service.event.PaymentEvent;
// import com.flightapp.payment_service.kafka.PaymentProducer;

// @Service
// public class PaymentConsumer {

//     @Autowired
//     private PaymentProducer paymentProducer;

//    private ObjectMapper objectMapper = new ObjectMapper();

//     @KafkaListener(topics = "booking-created", groupId = "payment-group")
//     public void consume(String message) throws Exception {   // 👈 CHANGE THIS

//         System.out.println("Raw message: " + message);

//         // 🔹 Convert JSON → BookingEvent
//         BookingEvent event = objectMapper.readValue(message, BookingEvent.class);

//         // 🔹 Your existing logic
//         System.out.println("Received booking for PNR: " + event.getPnr());

//         boolean success = Math.random() > 0.3;

//         PaymentEvent paymentEvent = new PaymentEvent();
//         paymentEvent.setPnr(event.getPnr());
//         paymentEvent.setStatus(success ? "SUCCESS" : "FAILED");

//         if (success) {
//             System.out.println("Sending PAYMENT SUCCESS for PNR: " + event.getPnr());
//             paymentProducer.sendPaymentSuccess(paymentEvent);
//         } else {
//             System.out.println("Sending PAYMENT FAILED for PNR: " + event.getPnr());
//             paymentProducer.sendPaymentFailed(paymentEvent);
//         }
//     }
// }