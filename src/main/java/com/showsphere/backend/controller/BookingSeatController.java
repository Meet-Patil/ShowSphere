
package com.showsphere.backend.controller;

import com.showsphere.backend.dto.BookingSeatRequestDTO;
import com.showsphere.backend.dto.BookingSeatResponseDTO;
import com.showsphere.backend.service.BookingSeatService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking-seats")
public class BookingSeatController {

    private final BookingSeatService service;

    public BookingSeatController(BookingSeatService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BookingSeatResponseDTO> addBookingSeat(
            @Valid  @RequestBody BookingSeatRequestDTO bookingSeat) {
        return ResponseEntity.ok(service.addBookingSeat(bookingSeat));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingSeatResponseDTO> getBookingSeatById(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.getBookingSeatById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookingSeatResponseDTO>> getAllBookingSeats() {
        return ResponseEntity.ok(service.getAllBookingSeats());
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<BookingSeatResponseDTO>> getBookingSeatsByBookingId(
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(
                service.getBookingSeatsByBookingId(bookingId));
    }

    @GetMapping("/seat/{seatId}")
    public ResponseEntity<List<BookingSeatResponseDTO>> getBookingSeatsBySeatId(
            @PathVariable Long seatId) {
        return ResponseEntity.ok(
                service.getBookingSeatsBySeatId(seatId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingSeatResponseDTO> updateBookingSeat(
            @PathVariable Long id,
            @Valid @RequestBody BookingSeatRequestDTO bookingSeat) {
        return ResponseEntity.ok(
                service.updateBookingSeat(id, bookingSeat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookingSeat(@PathVariable Long id) {
        service.deleteBookingSeat(id);
        return ResponseEntity.noContent().build();
    }
}
