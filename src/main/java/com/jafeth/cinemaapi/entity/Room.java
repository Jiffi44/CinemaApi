package com.jafeth.cinemaapi.entity;

import jakarta.persistence.*;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int maxGuests;

    @Column(nullable = false)
    private String technicalEquipment;

    public Room() {
    }

    public Room(String name, int maxGuests, String technicalEquipment) {
        this.name = name;
        this.maxGuests = maxGuests;
        this.technicalEquipment = technicalEquipment;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public String getTechnicalEquipment() {
        return technicalEquipment;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMaxGuests(int maxGuests) {
        this.maxGuests = maxGuests;
    }

    public void setTechnicalEquipment(String technicalEquipment) {
        this.technicalEquipment = technicalEquipment;
    }
}