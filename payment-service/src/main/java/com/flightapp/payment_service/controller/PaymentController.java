package com.flightapp.payment_service.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.flightapp.payment_service.event.BookingEvent;
import com.flightapp.payment_service.event.PaymentEvent;
import com.flightapp.payment_service.kafka.PaymentConsumer;
import com.flightapp.payment_service.kafka.PaymentProducer;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentProducer paymentProducer;

    @Value("${stripe.api.key}")
    private String apiKey;

    @GetMapping("/create-session")
public void createSession(@RequestParam String pnr, HttpServletResponse response) throws Exception {

    Stripe.apiKey = apiKey;

    SessionCreateParams params =
            SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl("http://localhost:8084/payment/success?pnr=" + pnr)
                    .setCancelUrl("http://localhost:8084/payment/cancel?pnr=" + pnr)
                    .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(1L)
                                    .setPriceData(
                                            SessionCreateParams.LineItem.PriceData.builder()
                                                    .setCurrency("inr")
                                                    .setUnitAmount(5000L * 100)
                                                    .setProductData(
                                                            SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                    .setName("Flight Ticket")
                                                                    .build()
                                                    )
                                                    .build()
                                    )
                                    .build()
                    )
                    .build();

    Session session = Session.create(params);

    // 🔥 Redirect browser directly
    response.sendRedirect(session.getUrl());
}
@GetMapping("/success")
public String paymentSuccess(@RequestParam String pnr) {

    BookingEvent booking = PaymentConsumer.bookingCache.get(pnr);

if (booking == null) {
    return "Booking not found for PNR: " + pnr;
}

    PaymentEvent event = new PaymentEvent();

    event.setPnr(booking.getPnr());
    event.setFirstName(booking.getFirstName());
    event.setLastName(booking.getLastName());
    event.setGender(booking.getGender());
    event.setDateOfBirth(booking.getDateOfBirth());
    event.setNationality(booking.getNationality());
    event.setPassportNumber(booking.getPassportNumber());
    event.setFlightNumber(booking.getFlightNumber());
    event.setFlightDate(booking.getFlightDate());
    event.setAmount(booking.getAmount());
    event.setStatus("SUCCESS");

    paymentProducer.sendPaymentSuccess(event);

    return "Payment Successful!";
}
@GetMapping("/cancel")
public String paymentFailed(@RequestParam String pnr) {

    PaymentEvent event = new PaymentEvent();
    event.setPnr(pnr); // TEMP
    event.setStatus("FAILED");

    paymentProducer.sendPaymentFailed(event);

    return "Payment Failed!";
}
}
