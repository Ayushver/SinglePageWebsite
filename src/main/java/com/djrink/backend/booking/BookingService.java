package com.djrink.backend.booking;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class BookingService {
 private final BookingRepository repository;
 public BookingService(BookingRepository repository){this.repository=repository;}
 @Transactional
 public Booking createBooking(BookingRequest request){
  return repository.save(new Booking(request.name().trim(),request.venue().trim(),request.city().trim(),request.date(),request.eventType().trim(),clean(request.setLength()),clean(request.budget()),request.phone().trim(),clean(request.notes())));
 }
 private String clean(String value){return value==null||value.isBlank()?null:value.trim();}
}
