
package com.showsphere.backend.service;

import com.showsphere.backend.dto.SeatRequestDTO;
import com.showsphere.backend.dto.SeatResponseDTO;
import com.showsphere.backend.entity.Screen;
import com.showsphere.backend.entity.Seat;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.SeatMapper;
import com.showsphere.backend.repository.ScreenRepository;
import com.showsphere.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(SeatRepository seatRepository, ScreenRepository screenRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }



    // 1. Add Seat
    public SeatResponseDTO addSeat(SeatRequestDTO dto) {
        Screen screen = screenRepository.findById(dto.getScreenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen not found with id: " + dto.getScreenId()));

        Seat seat = SeatMapper.toEntity(dto);
        seat.setScreen(screen);

        Seat savedSeat = seatRepository.save(seat);
        return SeatMapper.toResponseDTO(savedSeat);
    }

    // 2. Get Seat By ID
    public SeatResponseDTO getSeatById(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seat not found with id: " + id));

        return SeatMapper.toResponseDTO(seat);
    }

    // 3. Get All Seats
    public List<SeatResponseDTO> getAllSeats() {
        return seatRepository.findAll().stream()
                .map(SeatMapper::toResponseDTO).toList();
    }

    // 4. Get Seats By Screen ID
    public List<SeatResponseDTO> getSeatsByScreenId(Long screenId) {
        return seatRepository.findByScreenId(screenId).stream()
                .map(SeatMapper::toResponseDTO).toList();
    }

    // 5. Get Seats By Type
    public List<SeatResponseDTO> getSeatsByType(String seatType) {
        return seatRepository.findBySeatTypeIgnoreCase(seatType).stream()
                .map(SeatMapper::toResponseDTO).toList();
    }

    // 6. Update Seat
    public SeatResponseDTO updateSeat(Long id, SeatRequestDTO dto) {
        Seat existingSeat = seatRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seat not found with id: " + id));

        Screen screen = screenRepository.findById(dto.getScreenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen not found with id: " + dto.getScreenId()));

        existingSeat.setSeatNumber(dto.getSeatNumber());
        existingSeat.setSeatType(dto.getSeatType());
        existingSeat.setPrice(dto.getPrice());
        existingSeat.setScreen(screen);

        Seat savedSeat = seatRepository.save(existingSeat);
        return SeatMapper.toResponseDTO(savedSeat);
    }

    // 7. Delete Seat
    public void deleteSeat(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seat not found with id: " + id));

        seatRepository.delete(seat);
    }
}
