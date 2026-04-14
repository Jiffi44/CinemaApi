package com.jafeth.cinemaapi.entity;

import jakarta.persistence.*;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private Long screeningId;
    private double priceSek;

    public Ticket() {
    }

    //konstruktur
    public Ticket(Long customerId, Long screeningId, double priceSek) {
        this.customerId = customerId;
        this.screeningId = screeningId;
        this.priceSek = priceSek;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getScreeningId() {
        return screeningId;
    }

    public double getPriceSek() {
        return priceSek;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setScreeningId(Long screeningId) {
        this.screeningId = screeningId;
    }

    public void setPriceSek(double priceSek) {
        this.priceSek = priceSek;
    }
}