package com.rikkei.refactoring.strategy;

public class SweetBoxSeatStrategy implements SeatPricingStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice + 50000;
    }

}
