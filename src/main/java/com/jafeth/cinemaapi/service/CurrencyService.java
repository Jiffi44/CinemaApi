package com.jafeth.cinemaapi.service;

import org.springframework.stereotype.Service;

@Service
public class CurrencyService {

    // Fast växelkurs SEK till USD
    private static final double SEK_TO_USD = 0.095;


    //Konverterar pris från SEK till USD och avrundar till 2 decimaler
    public double sekToUsd(double sek) {
        return Math.round(sek * SEK_TO_USD * 100.0) / 100.0;
    }
}