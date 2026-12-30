package com.djrink.backend.booking;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/admin/bookings")
public class AdminBookingController {
 private final BookingRepository repository;
 public AdminBookingController(BookingRepository repository){this.repository=repository;}
 @GetMapping
 public List<Booking> getAllBookings(){return repository.findAllByOrderByCreatedAtDesc();}
}
