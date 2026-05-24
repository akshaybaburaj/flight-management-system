package com.flightapp.customer_service.event;


public class PaymentEvent {

    private String pnr;
    private String status; // SUCCESS / FAILED

    // getters
    public String getPnr() {
        return pnr;
    }

    public String getStatus() {
        return status;
    }

    // setters
    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}