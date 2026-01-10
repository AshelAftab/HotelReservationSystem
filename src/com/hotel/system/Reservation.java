package com.hotel.system;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Reservation {
    private int number;
    private LocalDate startDate;
    private LocalDate endDate;
    private ReservePayer payer;
    private List<HowMany> roomRequirements;

    public Reservation(int number, LocalDate startDate, LocalDate endDate, ReservePayer payer) {
        this.number = number;
        this.startDate = startDate;
        this.endDate = endDate;
        this.payer = payer;
        this.roomRequirements = new ArrayList<>();
    }
    public void addRoomRequirement(RoomType type, int count) {
        roomRequirements.add(new HowMany(count, type));
    }
    public int getNumber() { return number; }
    public List<HowMany> getRoomRequirements() { return roomRequirements; }
}