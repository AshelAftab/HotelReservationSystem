package com.hotel.test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import com.hotel.system.*;

public class HotelChainTest {
    private HotelChain chain;
    private RoomType standardType;
    @BeforeEach
    public void setup() {
        chain = new HotelChain("Global");
        Hotel hotel = new Hotel("City");
        standardType = new RoomType("Std", 100.0);
        hotel.addRoomType(standardType);
        hotel.addRoom(new Room(101, standardType));
        chain.addHotel(hotel);
    }
    @Test
    public void testMakeReservation() {
        ReservePayer payer = new ReservePayer("123", "ID");
        Reservation res = chain.makeReservation("City", LocalDate.now(), LocalDate.now().plusDays(1), payer, standardType, 1);
        assertNotNull(res);
    }
}