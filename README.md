# Room Reservation System

A Java application for managing hotel room bookings, designed to handle concurrent booking requests while maintaining data integrity.

## Project Overview

This room reservation system demonstrates a high-performance approach to handling multiple concurrent booking requests in a hotel management system. The application ensures thread safety and data integrity while processing requests from multiple users simultaneously.

## Features

- Singleton pattern for database access service
- Thread-safe room booking with concurrency control
- Different room types with varying availability and pricing
- Concurrent processing of booking requests
- Comprehensive booking summary output

## Technical Implementation

The system consists of several key components:

- **Room**: Represents a hotel room with properties like room number, type, price, and availability status
- **RoomDatabaseAccessService**: Singleton service that manages room data access and caching
- **BookingRequest**: Immutable data class containing details about a booking request
- **Main**: Application entry point that processes booking requests concurrently

## Prerequisites

- Java 21
- Maven 3.8 or higher
- IntelliJ IDEA or any other Java IDE

## Setup and Running

1. Clone the repository
2. Navigate to the project directory
3. Build the project with Maven:
   ```
   mvn clean install
   ```
4. Run the application:
   ```
   mvn exec:java -Dexec.mainClass="com.kayak.hotelsearch.Main"
   ```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── kayak/
│   │           └── hotelsearch/
│   │               ├── Main.java
│   │               ├── booking/
│   │               │   └── BookingRequest.java
│   │               └── room/
│   │                   ├── Room.java
│   │                   ├── RoomDatabaseAccessService.java
│   │                   └── RoomType.java
│   └── resources/
│       └── booking_requests.json
└── test/
    └── java/
        └── com/
            └── kayak/
                └── hotelsearch/
                    └── [test classes]
```

## Concurrency Management

The system uses several techniques to ensure thread safety:
- AtomicBoolean for room availability status
- Synchronized methods for critical booking operations
- ConcurrentHashMap for thread-safe room data caching
- ExecutorService for managing the thread pool

## Future Enhancements

- Add support for booking history and analytics
- Implement user authentication and authorization
- Add a REST API layer for web/mobile access
- Extend room filtering and search capabilities

## Notes:

* This is designed to be completed in 2 hours. Our suggestion is not to spend too much time on this challenge. 
* It is an open book exercise. You can use any tools and websites the way you would use in a real work environment.
* The code has to be compiled and run for each section, so that we can evaluate the output.
* If there is any part that is not clear to you, make a reasonable assumption, and state it in comment. Adjust code accordingly.
* The code has to run and finish gracefully no matter what.
* Make the output meaningful, and formatted in a way that is easy to read.

## Section 1 - Warming up

Make the app output your name to stderr and the answer to the work-from-office question to stdout. Read the code comment for details, and follow the instructions.

## Section 2 - Workable Code

Read the code, and based on the concept above, test and see if it works as intended. State what is the problem in std output, and fix it.

## Section 3 - Optimize the code

Given that code, and thinking in that this is a real website, what would you do to make it more performant?

## Section 4 - Find issues
There may be cases where the code works on the surface, but it is not correct and cause issues when handling with more data, more threads, more requests, etc. Find such potential issues and fix them.

## Section 5 - Bonus Points
### Bonus point 1
Find classes that can be immutable. Discuss if that's a good idea or not, and if so, implement it. If not, explain why.

### Bonus point 2
Write a thorough unit test to test for the RoomDatabaseAccessService class.

