package com.hotel.service;

import com.hotel.model.*;
import com.hotel.exception.RoomNotAvailableException;

import java.util.ArrayList;
import java.util.List;

public class HotelService {

    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public HotelService() {
        // Sample rooms
        rooms.add(new Room(101, "Single", 2000));
        rooms.add(new Room(102, "Double", 3500));
        rooms.add(new Room(103, "Suite", 5000));
    }

    public void showAvailableRooms() {
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
            }
        }
    }

    public void bookRoom(int bookingId, Customer customer, int roomNumber)
            throws RoomNotAvailableException {

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {

                if (!room.isAvailable()) {
                    throw new RoomNotAvailableException("Room is already booked!");
                }

                room.setAvailable(false);
                Booking booking = new Booking(bookingId, customer, room);
                bookings.add(booking);

                System.out.println("Booking Successful!");
                System.out.println(booking);
                return;
            }
        }

        System.out.println("Room not found!");
    }

    public void cancelBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                booking.getRoom().setAvailable(true);
                bookings.remove(booking);
                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Booking not found!");
    }
}