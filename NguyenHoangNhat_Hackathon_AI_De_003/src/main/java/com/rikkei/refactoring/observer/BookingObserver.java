package com.rikkei.refactoring.observer;

import com.rikkei.refactoring.model.Ticket;

public interface BookingObserver {

    void update(Ticket ticket);

}