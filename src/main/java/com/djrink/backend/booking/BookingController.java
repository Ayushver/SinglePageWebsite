package com.djrink.backend.booking;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service;
 public BookingController(BookingService service){this.service=service;}
 @PostMapping
 @ResponseStatus(HttpStatus.CREATED)
 public BookingResponse createBooking(@Valid @RequestBody BookingRequest request){return BookingResponse.from(service.createBooking(request));}
}
