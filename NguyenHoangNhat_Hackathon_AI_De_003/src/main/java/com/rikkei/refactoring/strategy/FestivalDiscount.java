package com.rikkei.refactoring.strategy;

public class FestivalDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total) {
        return total - 40000;
    }

}