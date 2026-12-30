package com.showsphere.backend.service;

import com.showsphere.backend.dto.BookingSeatRequestDTO;
import com.showsphere.backend.dto.BookingSeatResponseDTO;
import com.showsphere.backend.entity.Booking;
import com.showsphere.backend.entity.BookingSeat;
import com.showsphere.backend.entity.Seat;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.BookingSeatMapper;
import com.showsphere.backend.repository.BookingRepository;
import com.showsphere.backend.repository.BookingSeatRepository;
import com.showsphere.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + dto.getBookingId()));

        Seat seat = seatRepository.findById(dto.getSeatId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Seat not found with id: " + dto.getSeatId()));

        BookingSeat bookingSeat = BookingSeatMapper.toEntity(dto);
        bookingSeat.setBooking(booking);
        bookingSeat.setSeat(seat);

        BookingSeat savedBookingSeat = bookingSeatRepository.save(bookingSeat);

        return BookingSeatMapper.toResponseDTO(savedBookingSeat);
    }
    //2.Get Booking Seat BY ID
    public BookingSeatResponseDTO getBookingSeatById(Long id) {
        BookingSeat bookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking seat not found with id: " + id));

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
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking seat not found with id: " + id));

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + dto.getBookingId()));

        Seat seat = seatRepository.findById(dto.getSeatId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Seat not found with id: " + dto.getSeatId()));

        existingBookingSeat.setBooking(booking);
        existingBookingSeat.setSeat(seat);

        BookingSeat updatedBookingSeat = bookingSeatRepository.save(existingBookingSeat);

        return BookingSeatMapper.toResponseDTO(updatedBookingSeat);
    }

    public void deleteBookingSeat(Long id) {
        BookingSeat bookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking seat not found with id: " + id));

        bookingSeatRepository.delete(bookingSeat);
    }
}
