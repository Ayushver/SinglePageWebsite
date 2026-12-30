package com.djrink.backend.exception;
import org.springframework.dao.DataAccessException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> handleValidation(MethodArgumentNotValidException ex){
  Map<String,String> errors=new LinkedHashMap<>();
  ex.getBindingResult().getFieldErrors().forEach(e->errors.putIfAbsent(e.getField(),e.getDefaultMessage()));
  return response(HttpStatus.BAD_REQUEST,"Please check the submitted booking details.",errors);
 }
 @ExceptionHandler(HttpMessageNotReadableException.class)
 public ResponseEntity<Map<String,Object>> handleUnreadable(HttpMessageNotReadableException ex){return response(HttpStatus.BAD_REQUEST,"Request body is missing or contains invalid values.",Map.of());}
 @ExceptionHandler(DataAccessException.class)
 public ResponseEntity<Map<String,Object>> handleDatabase(DataAccessException ex){return response(HttpStatus.SERVICE_UNAVAILABLE,"Booking storage is temporarily unavailable. Please try again later.",Map.of());}
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,Object>> handleUnexpected(Exception ex){return response(HttpStatus.INTERNAL_SERVER_ERROR,"Unable to process the request right now. Please try again later.",Map.of());}
 private ResponseEntity<Map<String,Object>> response(HttpStatus status,String message,Map<String,?> errors){
  Map<String,Object> body=new LinkedHashMap<>();body.put("timestamp",Instant.now());body.put("status",status.value());body.put("message",message);if(!errors.isEmpty())body.put("errors",errors);
  return ResponseEntity.status(status).body(body);
 }
}
