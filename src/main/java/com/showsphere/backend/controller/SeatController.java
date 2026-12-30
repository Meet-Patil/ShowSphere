package com.showsphere.backend.controller;

import com.showsphere.backend.dto.SeatRequestDTO;
import com.showsphere.backend.dto.SeatResponseDTO;

import com.showsphere.backend.service.SeatService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping
    public ResponseEntity<SeatResponseDTO> addSeat(@Valid @RequestBody SeatRequestDTO seat){
        return ResponseEntity.ok(seatService.addSeat(seat));
    }
    @GetMapping("/{id}")
    public ResponseEntity<SeatResponseDTO> getSeatById(@PathVariable Long id){
        return ResponseEntity.ok(seatService.getSeatById(id));
    }
    @GetMapping
    public ResponseEntity<List<SeatResponseDTO>> getAllSeats(){
        return ResponseEntity.ok(seatService.getAllSeats());
    }
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<SeatResponseDTO>> getSeatsByScreenId(
            @PathVariable Long screenId ){
        return ResponseEntity.ok(seatService.getSeatsByScreenId(screenId));
    }

    @GetMapping("/type/{seatType}")
    public ResponseEntity<List<SeatResponseDTO>> getSeatsByType(
            @PathVariable String seatType) {
        return ResponseEntity.ok(seatService.getSeatsByType(seatType));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeatResponseDTO> updateSeat(
            @PathVariable Long id,
            @Valid @RequestBody SeatRequestDTO seat) {
        return ResponseEntity.ok(seatService.updateSeat(id, seat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeat(@PathVariable Long id) {
        seatService.deleteSeat(id);
        return ResponseEntity.noContent().build();
    }

}
