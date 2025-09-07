package com.kayak.hotelsearch;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kayak.hotelsearch.booking.BookingRequest;
import com.kayak.hotelsearch.room.Room;
import com.kayak.hotelsearch.room.RoomDatabaseAccessService;

public class Main {

    private static final ConcurrentLinkedQueue<BookingRequest> incomingRequests = new ConcurrentLinkedQueue<>();

    public static void main(String[] args) {
        // Your name
        System.err.println("Dhrumil");
        
        // This position (Java Search Engineer) requires presence in our Cambridge or Concord MA office at least
        //    3 days a week. Output your preferred office.
        System.out.println("Cambridge");
        
        // Initialize the room database
        RoomDatabaseAccessService.getInstance();
        
        // Start thread pool
        ExecutorService executor = Executors.newFixedThreadPool(10);
        
        // Load booking requests first
        readBookingRequests("src/main/resources/booking_requests.json");
        
        // Process booking requests
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                while (!incomingRequests.isEmpty()) {
                    try {
                        BookingRequest request = incomingRequests.poll();
                        if (request == null) {
                            continue;
                        }
                        
                        // System.out.println("Thread " + Thread.currentThread().getName() + " processing request for room " + request.getRoomNumber() + " by " + request.getGuest());
                        // Process the booking request
                        bookRoom(request.getRoomNumber(), request.getGuest());
                        // System.out.println("Thread " + Thread.currentThread().getName() + " finished processing request for room " + request.getRoomNumber() + " by " + request.getGuest());
                    } catch (Exception e) {
                        System.err.println("Error processing booking request: " + e.getMessage());
                    }
                }
                return null;
            });
        }
        
        // Shutdown executor gracefully
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            System.err.println("Executor service termination interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        
        // Print booking summary
        printBookingSummary();
    }

    public static synchronized void bookRoom(int roomNumber, String guest) {
        Room room = RoomDatabaseAccessService.getInstance().loadRoom(roomNumber);
        if (room != null && room.isAvailable()) {
            room.bookRoom();
            System.out.println("    Room " + roomNumber + " booked by " + guest);
        } else {
            System.out.println("    Room " + roomNumber + " is not available for " + guest);
        }
    }

    public static void readBookingRequests(String filename) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            List<BookingRequest> requests = mapper.readValue(new File(filename), new TypeReference<List<BookingRequest>>() {});
            incomingRequests.addAll(requests);
        } catch (IOException e) {
            System.err.println("Error reading booking requests: " + e.getMessage());
        }
    }
    
    public static void printBookingSummary() {
        System.out.println("\n===== Room Booking Summary =====");
        for (int roomNumber = 101; roomNumber <= 107; roomNumber++) {
            Room room = RoomDatabaseAccessService.getInstance().loadRoom(roomNumber);
            if (room != null) {
                String status = room.isAvailable() ? "Available" : "Not Available";
                System.out.println("Room " + roomNumber + ": " + status + " (Room Type: " + room.getRoomType() + ", Price: $" + room.getPrice() + ")");
            }
        }
        System.out.println("===============================");
    }
}
