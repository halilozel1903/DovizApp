package com.halil.ozel.dovizapp;

import java.time.LocalDate;

/** How much of {@code currency} one euro buys on {@code date}. */
public record ExchangeRate(String currency, double value, LocalDate date) {
}
