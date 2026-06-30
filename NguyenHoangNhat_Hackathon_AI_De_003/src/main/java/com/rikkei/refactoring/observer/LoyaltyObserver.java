package com.rikkei.refactoring.observer;

import com.rikkei.refactoring.model.Ticket;

public class LoyaltyObserver implements BookingObserver {

    @Override
    public void update(Ticket ticket) {

        System.out.println("Add Loyalty Point");

    }

}