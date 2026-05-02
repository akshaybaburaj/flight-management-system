package com.flightapp.payment_service.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightapp.payment_service.event.PaymentEvent;
import com.flightapp.payment_service.producer.PaymentProducer;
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
public void createSession(HttpServletResponse response) throws Exception {

    Stripe.apiKey = apiKey;

    SessionCreateParams params =
            SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl("http://localhost:8084/success")
                    .setCancelUrl("http://localhost:8084/cancel")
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
public String paymentSuccess() {

    PaymentEvent event = new PaymentEvent();
    event.setPnr("P123"); // TEMP (we improve later)
    event.setStatus("SUCCESS");

    paymentProducer.sendPaymentSuccess(event);

    return "Payment Successful!";
}
@GetMapping("/cancel")
public String paymentFailed() {

    PaymentEvent event = new PaymentEvent();
    event.setPnr("P123"); // TEMP
    event.setStatus("FAILED");

    paymentProducer.sendPaymentFailed(event);

    return "Payment Failed!";
}
}
