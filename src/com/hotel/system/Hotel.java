package com.hotel.system;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Hotel {
    private String name;
    private List<Room> rooms = new ArrayList<>();
    private List<RoomType> roomTypes = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel(String name) { this.name = name; }
    public void addRoomType(RoomType type) { roomTypes.add(type); }
    public void addRoom(Room room) { rooms.add(room); }
    public List<Room> getRooms() { return rooms; }
    public String getName() { return name; }

    public boolean isTypeAvailable(RoomType type, int count) {
        int avail = 0;
        for (Room r : rooms) {
            if (r.getRoomType().equals(type) && r.isFree()) avail++;
        }
        return avail >= count;
    }
    public Reservation createReservation(LocalDate start, LocalDate end, ReservePayer payer) {
        Reservation res = new Reservation(reservations.size() + 1, start, end, payer);
        reservations.add(res);
        return res;
    }
}