package com.jafeth.cinemaapi.service;

import org.springframework.stereotype.Service;

@Service
public class CurrencyService {

    private static final double SEK_TO_USD = 0.095;

    public double sekToUsd(double sek) {
        return Math.round(sek * SEK_TO_USD * 100.0) / 100.0;
    }
}