package com.rikkei.refactoring.model;

import java.util.List;

public class Ticket {

    private User user;
    private ShowTime showTime;
    private List<Seat> seats;
    private double totalPrice;

    public Ticket(User user,
                  ShowTime showTime,
                  List<Seat> seats,
                  double totalPrice) {

        this.user = user;
        this.showTime = showTime;
        this.seats = seats;
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Ticket Total = " + totalPrice;
    }
}