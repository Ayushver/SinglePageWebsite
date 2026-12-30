package com.djrink.backend.booking;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
@Entity
@Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=120) private String name;
 @Column(nullable=false,length=180) private String venue;
 @Column(nullable=false,length=100) private String city;
 @Column(name="event_date",nullable=false) private LocalDate date;
 @Column(name="event_type",nullable=false,length=80) private String eventType;
 @Column(name="set_length",length=40) private String setLength;
 @Column(length=100) private String budget;
 @Column(nullable=false,length=30) private String phone;
 @Column(columnDefinition="text") private String notes;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private BookingStatus status=BookingStatus.PENDING;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
 @PrePersist void onCreate(){createdAt=Instant.now();}
 protected Booking(){}
 public Booking(String name,String venue,String city,LocalDate date,String eventType,String setLength,String budget,String phone,String notes){
  this.name=name;this.venue=venue;this.city=city;this.date=date;this.eventType=eventType;this.setLength=setLength;this.budget=budget;this.phone=phone;this.notes=notes;
 }
 public UUID getId(){return id;} public String getName(){return name;} public String getVenue(){return venue;} public String getCity(){return city;} public LocalDate getDate(){return date;} public String getEventType(){return eventType;} public String getSetLength(){return setLength;} public String getBudget(){return budget;} public String getPhone(){return phone;} public String getNotes(){return notes;} public BookingStatus getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
}
