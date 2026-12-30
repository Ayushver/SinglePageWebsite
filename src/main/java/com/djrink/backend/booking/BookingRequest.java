package com.djrink.backend.booking;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record BookingRequest(
 @NotBlank @Size(max=120) String name,
 @NotBlank @Size(max=180) String venue,
 @NotBlank @Size(max=100) String city,
 @NotNull @FutureOrPresent LocalDate date,
 @NotBlank @Size(max=80) String eventType,
 @Size(max=40) String setLength,
 @Size(max=100) String budget,
 @NotBlank @Pattern(regexp="^[+0-9() .-]{7,30}$") String phone,
 @Size(max=3000) String notes
) {}
