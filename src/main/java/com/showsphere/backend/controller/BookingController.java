package com.showsphere.backend.controller;

import com.showsphere.backend.dto.BookingRequestDTO;
import com.showsphere.backend.dto.BookingResponseDTO;
import com.showsphere.backend.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO booking){
        return ResponseEntity.ok(service.createBooking(booking));
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(@PathVariable Long id){
        return  ResponseEntity.ok(service.getBookingById(id));
    }
    @GetMapping
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings(){
        return ResponseEntity.ok(service.getAllBookings());
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByUserId(
            @PathVariable Long userId
    ){
        return ResponseEntity.ok(service.getBookingsByUserId(userId));
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByStatus(@PathVariable String status){
        return ResponseEntity.ok(service.getBookingsByStatus(status));
    }
    @PutMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody BookingRequestDTO booking){
        return ResponseEntity.ok(service.updateBooking(id, booking));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking (@PathVariable Long id){
        service.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
