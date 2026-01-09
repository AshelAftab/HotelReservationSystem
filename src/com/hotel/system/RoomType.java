package com.hotel.system;
public class RoomType {
    private String name;
    private double cost;
    public RoomType(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }
    public double getCost() { return cost; }
}