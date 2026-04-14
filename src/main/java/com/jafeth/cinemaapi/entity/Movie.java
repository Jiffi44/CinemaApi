package com.jafeth.cinemaapi.entity;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;
    private int length;
    private int ageLimit;

    public Movie() {
    }

    //constructor
    public Movie(String title, String genre, int length, int ageLimit) {
        this.title = title;
        this.genre = genre;
        this.length = length;
        this.ageLimit = ageLimit;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getLength() {
        return length;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public void setAgeLimit(int ageLimit) {
        this.ageLimit = ageLimit;
    }
}