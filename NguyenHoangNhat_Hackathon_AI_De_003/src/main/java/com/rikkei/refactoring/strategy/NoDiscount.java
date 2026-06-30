package com.rikkei.refactoring.strategy;

public class NoDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total) {
        return total;
    }

}