package com.hotel.system;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class HotelChain {
    private String name;
    private List<Hotel> hotels = new ArrayList<>();

    public HotelChain(String name) { this.name = name; }
    public void addHotel(Hotel hotel) { hotels.add(hotel); }

    public Reservation makeReservation(String hotelName, LocalDate start, LocalDate end, ReservePayer payer, RoomType type, int count) {
        Hotel hotel = findHotel(hotelName);
        if (hotel == null || !hotel.isTypeAvailable(type, count)) throw new IllegalStateException("Error: Unable to book.");
        Reservation res = hotel.createReservation(start, end, payer);
        res.addRoomRequirement(type, count);
        return res;
    }
    public void checkInGuest(String hotelName, int roomNumber, Guest guest) {
        Room r = findRoom(hotelName, roomNumber);
        if (r != null) r.checkInGuest(guest);
    }
    private Hotel findHotel(String name) {
        for (Hotel h : hotels) if (h.getName().equalsIgnoreCase(name)) return h;
        return null;
    }
    private Room findRoom(String hotelName, int roomNumber) {
        Hotel h = findHotel(hotelName);
        if (h != null) for (Room r : h.getRooms()) if (r.getNumber() == roomNumber) return r;
        return null;
    }
}