package com.hotel.test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import com.hotel.system.*;

public class RoomTest {
    @Test
    public void testRoomReservationTransition() {
        RoomType type = new RoomType("Double", 100.0);
        Room room = new Room(101, type);
        room.makeReservation();
        assertEquals(Room.RoomState.RESERVED, room.getState());
    }
    @ParameterizedTest
    @ValueSource(doubles = {100.0, 200.0})
    public void testRoomTypeCreation(double cost) {
        RoomType type = new RoomType("Luxury", cost);
        assertEquals(cost, type.getCost());
    }
}