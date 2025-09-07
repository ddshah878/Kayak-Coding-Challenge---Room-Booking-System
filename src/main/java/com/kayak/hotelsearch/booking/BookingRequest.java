package com.kayak.hotelsearch.booking;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@NoArgsConstructor(force = true) // Force initialization of final fields with default values
@AllArgsConstructor
public final class BookingRequest {
    private final int roomNumber;
    private final String guest;
}
