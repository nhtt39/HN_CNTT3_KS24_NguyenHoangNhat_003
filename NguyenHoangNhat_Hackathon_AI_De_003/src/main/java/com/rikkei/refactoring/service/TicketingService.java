package com.rikkei.refactoring.service;

import com.rikkei.refactoring.factory.DiscountFactory;
import com.rikkei.refactoring.factory.SeatStrategyFactory;
import com.rikkei.refactoring.model.*;
import com.rikkei.refactoring.observer.BookingObserver;
import com.rikkei.refactoring.strategy.DiscountStrategy;
import com.rikkei.refactoring.strategy.SeatPricingStrategy;

import java.util.ArrayList;
import java.util.List;

public class TicketingService {

    private final List<BookingObserver> observers = new ArrayList<>();

    public void addObserver(BookingObserver observer){

        observers.add(observer);

    }

    public Ticket bookTicket(User user,
                             ShowTime show,
                             List<Seat> seats,
                             String discountCode){

        double total = 0;

        for(Seat seat : seats){

            SeatPricingStrategy strategy =
                    SeatStrategyFactory.getStrategy(seat.getType());

            total += strategy.calculatePrice(show.getBasePrice());

        }

        DiscountStrategy discount =
                DiscountFactory.getStrategy(discountCode);

        total = discount.applyDiscount(total);

        Ticket ticket =
                new Ticket(user,show,seats,total);

        for(BookingObserver observer : observers){

            observer.update(ticket);

        }

        return ticket;

    }

}