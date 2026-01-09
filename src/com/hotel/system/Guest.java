package com.hotel.system;
public class Guest {
    private String name;
    private String address;
    public Guest(String name, String address) {
        this.name = name;
        this.address = address;
    }
    public String getName() { return name; }
}