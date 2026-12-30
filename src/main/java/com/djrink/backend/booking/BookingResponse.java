package com.djrink.backend.booking;
import java.time.Instant;
import java.util.UUID;
public record BookingResponse(String message, UUID id, BookingStatus status, Instant createdAt) {
 public static BookingResponse from(Booking booking){return new BookingResponse("Booking inquiry received successfully",booking.getId(),booking.getStatus(),booking.getCreatedAt());}
}
