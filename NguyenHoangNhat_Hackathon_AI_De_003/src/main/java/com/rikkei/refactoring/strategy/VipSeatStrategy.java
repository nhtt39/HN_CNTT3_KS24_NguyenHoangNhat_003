package com.rikkei.refactoring.strategy;

public class VipSeatStrategy implements SeatPricingStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice + 20000;
    }

}