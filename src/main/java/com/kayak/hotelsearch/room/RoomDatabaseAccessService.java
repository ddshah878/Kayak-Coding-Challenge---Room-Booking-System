package com.kayak.hotelsearch.room;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RoomDatabaseAccessService {
    private static volatile RoomDatabaseAccessService instance;
    private static final Object LOCK = new Object();

    // Using ConcurrentHashMap for thread safety
    private static final Map<Integer, Room> roomCache = new ConcurrentHashMap<>();

    private RoomDatabaseAccessService() {
        // private constructor to prevent instantiation
        initializeRooms();
    }
    
    public static RoomDatabaseAccessService getInstance() {
        if (instance == null) {
            synchronized (LOCK) {
                if (instance == null) {
                    instance = new RoomDatabaseAccessService();
                    System.out.println("RoomDatabaseAccessService initialized");
                }
            }
        }
        return instance;
    }
    
    private void initializeRooms() {
        Room room1 = new Room(101, RoomType.SINGLE, 100.0, true);
        Room room2 = new Room(102, RoomType.DOUBLE, 200.0, true);
        Room room3 = new Room(103, RoomType.SINGLE, 100.0, false);
        Room room4 = new Room(104, RoomType.DOUBLE, 200.0, true);
        Room room5 = new Room(105, RoomType.DELUXE, 400.0, false);
        Room room6 = new Room(106, RoomType.STANDARD, 200.0, true);
        Room room7 = new Room(107, RoomType.SUITE, 600.0, false);

        roomCache.put(room1.getRoomNumber(), room1);
        roomCache.put(room2.getRoomNumber(), room2);
        roomCache.put(room3.getRoomNumber(), room3);
        roomCache.put(room4.getRoomNumber(), room4);
        roomCache.put(room5.getRoomNumber(), room5);
        roomCache.put(room6.getRoomNumber(), room6);
        roomCache.put(room7.getRoomNumber(), room7);
    }

    public Room loadRoom(int roomNumber) {
        // Simulate a database access
        System.out.println("Loading room " + roomNumber + " from database");
        return roomCache.get(roomNumber);
    }
    
    // Method to get all rooms for reporting
    public Map<Integer, Room> getAllRooms() {
        return new HashMap<>(roomCache);
    }
}
