package com.kayak.hotelsearch.room;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@NoArgsConstructor(force = true) // Force initialization of final fields with default values
@AllArgsConstructor // Constructor with all fields
public class Room {
    private final int roomNumber;
    private final RoomType roomType;
    private final double price;
    private AtomicBoolean isAvailable = new AtomicBoolean(false);

    // Constructor for the common case with isAvailable parameter
    public Room(int roomNumber, RoomType roomType, double price, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = new AtomicBoolean(isAvailable);
    }

    public synchronized boolean bookRoom() {
        if (isAvailable.get()) {
            isAvailable.set(false);
            return true; // Booking successful
        } else {
            return false; // Room already booked
        }
    }

    public synchronized boolean unbookRoom() {
        if (!isAvailable.get()) {
            isAvailable.set(true);
            return true; // Unbooking successful
        } else {
            return false; // Room already available
        }
    }

    public boolean isAvailable() {
        return isAvailable.get();
    }
}
