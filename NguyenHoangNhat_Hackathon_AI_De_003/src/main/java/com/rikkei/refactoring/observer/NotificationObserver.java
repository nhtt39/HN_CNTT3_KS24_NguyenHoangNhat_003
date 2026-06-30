package com.rikkei.refactoring.observer;

import com.rikkei.refactoring.model.Ticket;

public class NotificationObserver implements BookingObserver {

    @Override
    public void update(Ticket ticket) {

        System.out.println("Push Notification: Ticket booked!");

    }

}