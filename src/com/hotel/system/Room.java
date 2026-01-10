package com.hotel.system;
public class Room {
    public enum RoomState { FREE, RESERVED, OCCUPIED }
    private int number;
    private RoomType roomType;
    private RoomState state;
    private Guest occupant;

    public Room(int number, RoomType roomType) {
        this.number = number;
        this.roomType = roomType;
        this.state = RoomState.FREE;
    }
    public int getNumber() { return number; }
    public RoomType getRoomType() { return roomType; }
    public RoomState getState() { return state; }
    public Guest getOccupant() { return occupant; }

    public void makeReservation() {
        if (state != RoomState.FREE) throw new IllegalStateException("Room not free.");
        this.state = RoomState.RESERVED;
    }
    public void checkInGuest(Guest guest) {
        this.occupant = guest;
        this.state = RoomState.OCCUPIED;
    }
    public void checkOutGuest() {
        this.occupant = null;
        this.state = RoomState.FREE;
    }
    public void cancelReservation() { this.state = RoomState.FREE; }
    public boolean isFree() { return state == RoomState.FREE; }
}