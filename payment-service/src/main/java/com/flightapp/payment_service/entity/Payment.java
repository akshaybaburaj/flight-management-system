package com.flightapp.payment_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // tells JPA this is a DB table
@Table(name = "PAYMENTS") // table name in Oracle
public class Payment {

    @Id
    private String pnr; // primary key (unique booking id)

    private Double amount;

    private String status; // SUCCESS / FAILED

    // getters
    public String getPnr() {
        return pnr;
    }

    public Double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    // setters
    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
