package com.jafeth.cinemaapi.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private int numberOfGuests;

    @Column(nullable = false, length = 100)
    private String desiredShow;

    @Column(nullable = false)
    private LocalDate bookingDate;

    @Column(length = 255)
    private String technicalEquipment;

    @Column(nullable = false)
    private double totalPriceSek;

    @Column(nullable = false)
    private double totalPriceUsd;

    @Column(nullable = false)
    private boolean active;

    public Booking() {
    }

    public Booking(Long customerId, Long roomId, int numberOfGuests, String desiredShow,
                   LocalDate bookingDate, String technicalEquipment,
                   double totalPriceSek, double totalPriceUsd, boolean active) {
        this.customerId = customerId;
        this.roomId = roomId;
        this.numberOfGuests = numberOfGuests;
        this.desiredShow = desiredShow;
        this.bookingDate = bookingDate;
        this.technicalEquipment = technicalEquipment;
        this.totalPriceSek = totalPriceSek;
        this.totalPriceUsd = totalPriceUsd;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public String getDesiredShow() {
        return desiredShow;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getTechnicalEquipment() {
        return technicalEquipment;
    }

    public double getTotalPriceSek() {
        return totalPriceSek;
    }

    public double getTotalPriceUsd() {
        return totalPriceUsd;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public void setDesiredShow(String desiredShow) {
        this.desiredShow = desiredShow;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setTechnicalEquipment(String technicalEquipment) {
        this.technicalEquipment = technicalEquipment;
    }

    public void setTotalPriceSek(double totalPriceSek) {
        this.totalPriceSek = totalPriceSek;
    }

    public void setTotalPriceUsd(double totalPriceUsd) {
        this.totalPriceUsd = totalPriceUsd;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}