package com.rikkei.refactoring.strategy;

public class NormalSeatStrategy implements SeatPricingStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice;
    }

}