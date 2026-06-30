package com.rikkei.refactoring.model;

public class User {

    private String name;
    private int points;

    public User(String name) {
        this.name = name;
    }

    public void addPoints(int point) {
        this.points += point;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }
}