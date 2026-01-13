package com.hotel.system;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== HOTEL RESERVATION SYSTEM STARTING ===");
        HotelChain chain = new HotelChain("Global Hotels");
        Hotel hotel = new Hotel("City Branch");
        RoomType single = new RoomType("Single", 50.0);
        hotel.addRoomType(single);
        hotel.addRoom(new Room(101, single));
        chain.addHotel(hotel);

        System.out.println(">> Created Hotel and Room 101");

        try {
            ReservePayer payer = new ReservePayer("Card", "ID");
            chain.makeReservation("City Branch", LocalDate.now(), LocalDate.now().plusDays(2), payer, single, 1);
            System.out.println("SUCCESS: Reservation Created!");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }
    }
}