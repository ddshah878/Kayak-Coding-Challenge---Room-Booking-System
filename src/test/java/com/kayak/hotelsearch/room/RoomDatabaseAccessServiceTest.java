package com.kayak.hotelsearch.room;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Assertions;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class RoomDatabaseAccessServiceTest {

    private static RoomDatabaseAccessService service;

    @BeforeAll
    public static void setup() {
        service = RoomDatabaseAccessService.getInstance();
    }

    @Test
    public void testGetInstance() {
        RoomDatabaseAccessService instance1 = RoomDatabaseAccessService.getInstance();
        RoomDatabaseAccessService instance2 = RoomDatabaseAccessService.getInstance();
        
        // Test singleton pattern
        Assertions.assertSame(instance1, instance2, "getInstance should return the same instance");
    }

    @Test
    public void testLoadRoom() {
        Room room = service.loadRoom(101);
        
        Assertions.assertNotNull(room, "Room should not be null");
        Assertions.assertEquals(101, room.getRoomNumber(), "Room number should be 101");
        Assertions.assertEquals(RoomType.SINGLE, room.getRoomType(), "Room type should be SINGLE");
    }

    @Test
    public void testLoadNonExistentRoom() {
        Room room = service.loadRoom(999);
        
        Assertions.assertNull(room, "Non-existent room should return null");
    }

    @Test
    public void testConcurrentRoomBooking() throws InterruptedException {
        int roomNumber = 104; // Room that is initially available
        Room room = service.loadRoom(roomNumber);
        Assertions.assertTrue(room.isAvailable(), "Room should initially be available");
        
        // Reset room to available for test
        if (!room.isAvailable()) {
            room.unbookRoom();
        }
        
        int numberOfThreads = 5;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);
        CountDownLatch latch = new CountDownLatch(numberOfThreads);
        
        // Track successful bookings
        int[] successCount = new int[1];
        
        // Try to book the same room concurrently
        for (int i = 0; i < numberOfThreads; i++) {
            executorService.submit(() -> {
                try {
                    if (room.bookRoom()) {
                        successCount[0]++;
                    }
                } finally {
                    latch.countDown();
                }
            });
        }
        
        latch.await(5, TimeUnit.SECONDS);
        executorService.shutdown();
        
        Assertions.assertEquals(1, successCount[0], "Only one thread should successfully book the room");
        Assertions.assertFalse(room.isAvailable(), "Room should not be available after booking");
        
        // Clean up - make room available again
        room.unbookRoom();
    }
    
    @Test
    public void testGetAllRooms() {
        Map<Integer, Room> allRooms = service.getAllRooms();
        
        Assertions.assertNotNull(allRooms, "All rooms map should not be null");
        Assertions.assertFalse(allRooms.isEmpty(), "All rooms map should not be empty");
        Assertions.assertTrue(allRooms.size() >= 7, "There should be at least 7 rooms");
    }
} 