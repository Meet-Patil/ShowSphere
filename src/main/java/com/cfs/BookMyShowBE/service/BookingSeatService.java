package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.dto.BookingSeatRequestDTO;
import com.cfs.BookMyShowBE.dto.BookingSeatResponseDTO;
import com.cfs.BookMyShowBE.entity.Booking;
import com.cfs.BookMyShowBE.entity.BookingSeat;
import com.cfs.BookMyShowBE.entity.Seat;
import com.cfs.BookMyShowBE.mapper.BookingMapper;
import com.cfs.BookMyShowBE.mapper.BookingSeatMapper;
import com.cfs.BookMyShowBE.repository.BookingRepository;
import com.cfs.BookMyShowBE.repository.BookingSeatRepository;
import com.cfs.BookMyShowBE.repository.SeatRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingSeatService {

    private final BookingSeatRepository bookingSeatRepository;
    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public BookingSeatService(BookingSeatRepository bookingSeatRepository, BookingRepository bookingRepository, SeatRepository seatRepository) {
        this.bookingSeatRepository = bookingSeatRepository;
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
    }



    //1.Add BookingSeat
    public BookingSeatResponseDTO addBookingSeat(BookingSeatRequestDTO dto) {
        BookingSeat bookingSeat = BookingSeatMapper.toEntity(dto);

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Seat seat = seatRepository.findById(dto.getSeatId())
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        bookingSeat.setBooking(booking);
        bookingSeat.setSeat(seat);

        BookingSeat savedBookingSeat = bookingSeatRepository.save(bookingSeat);

        return BookingSeatMapper.toResponseDTO(savedBookingSeat);
    }
    //2.Get Booking Seat BY ID
    public BookingSeatResponseDTO getBookingSeatById(Long id) {
        BookingSeat bookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking seat not found"));

        return BookingSeatMapper.toResponseDTO(bookingSeat);
    }

    //3.Get all Booking seats
    public List<BookingSeatResponseDTO> getAllBookingSeats() {
        return bookingSeatRepository.findAll()
                .stream()
                .map(BookingSeatMapper::toResponseDTO)
                .toList();
    }
    //4.Get Booking Seats By Booking ID
    public List<BookingSeatResponseDTO> getBookingSeatsByBookingId(Long bookingId) {
        return bookingSeatRepository.findByBookingId(bookingId)
                .stream()
                .map(BookingSeatMapper::toResponseDTO)
                .toList();
    }
    //5.Get Booking Seats By Seat ID
    public List<BookingSeatResponseDTO> getBookingSeatsBySeatId(Long seatId) {
        return bookingSeatRepository.findBySeatId(seatId)
                .stream()
                .map(BookingSeatMapper::toResponseDTO)
                .toList();
    }
    //6. Update Booking Seat
    public BookingSeatResponseDTO updateBookingSeat(Long id, BookingSeatRequestDTO dto) {
        BookingSeat existingBookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking seat not found"));

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Seat seat = seatRepository.findById(dto.getSeatId())
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        existingBookingSeat.setBooking(booking);
        existingBookingSeat.setSeat(seat);

        BookingSeat updatedBookingSeat = bookingSeatRepository.save(existingBookingSeat);

        return BookingSeatMapper.toResponseDTO(updatedBookingSeat);
    }
    public void deleteBookingSeat(Long id) {
        BookingSeat bookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking seat not found"));

        bookingSeatRepository.delete(bookingSeat);
    }
}
