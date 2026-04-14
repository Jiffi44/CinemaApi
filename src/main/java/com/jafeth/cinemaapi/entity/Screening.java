package com.jafeth.cinemaapi.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "screenings")
public class Screening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long movieId;

    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private LocalDateTime screeningDateTime;

    @Column(nullable = false)
    private double ticketPriceSek;

    public Screening() {
    }

    public Screening(Long movieId, Long roomId, LocalDateTime screeningDateTime, double ticketPriceSek) {
        this.movieId = movieId;
        this.roomId = roomId;
        this.screeningDateTime = screeningDateTime;
        this.ticketPriceSek = ticketPriceSek;
    }

    public Long getId() {
        return id;
    }

    public Long getMovieId() {
        return movieId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public LocalDateTime getScreeningDateTime() {
        return screeningDateTime;
    }

    public double getTicketPriceSek() {
        return ticketPriceSek;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public void setScreeningDateTime(LocalDateTime screeningDateTime) {
        this.screeningDateTime = screeningDateTime;
    }

    public void setTicketPriceSek(double ticketPriceSek) {
        this.ticketPriceSek = ticketPriceSek;
    }
}