
package com.showsphere.backend.service;

import com.showsphere.backend.dto.BookingRequestDTO;
import com.showsphere.backend.dto.BookingResponseDTO;
import com.showsphere.backend.entity.*;
import com.showsphere.backend.entity.*;
import com.showsphere.backend.exception.BusinessException;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.mapper.BookingMapper;
import com.showsphere.backend.repository.*;
import com.showsphere.backend.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class BookingService {


    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final BookingSeatRepository bookingSeatRepository;

    public BookingService(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            ShowRepository showRepository,
            SeatRepository seatRepository,
            BookingSeatRepository bookingSeatRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.bookingSeatRepository = bookingSeatRepository;
    }
    // 1. Create Booking

    @Transactional
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {

        if (dto.getSeatIds() == null || dto.getSeatIds().isEmpty()) {
            throw new BusinessException("Please select at least one seat");
        }

        if (new HashSet<>(dto.getSeatIds()).size() != dto.getSeatIds().size()) {
            throw new BusinessException("Duplicate seat IDs are not allowed");
        }

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + dto.getUserId()));

        Show show = showRepository.findById(dto.getShowId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + dto.getShowId()));

        List<Seat> seats = seatRepository.findAllById(dto.getSeatIds());

        if (seats.size() != dto.getSeatIds().size()) {
            throw new ResourceNotFoundException("One or more seats not found");
        }

        for (Seat seat : seats) {
            if (!seat.getScreen().getId().equals(show.getScreen().getId())) {
                throw new BusinessException(
                        "Seat does not belong to this show's screen");
            }

            if (seat.getPrice() == null) {
                throw new BusinessException("Seat price is missing");
            }
        }

        List<BookingSeat> bookedSeats =
                bookingSeatRepository.findBookedSeats(
                        dto.getSeatIds(),
                        show.getId(),
                        List.of("PENDING", "CONFIRMED")
                );

        if (!bookedSeats.isEmpty()) {
            throw new BusinessException("One or more seats are already booked");
        }

        Booking booking = BookingMapper.toEntity(dto);

        booking.setUser(user);
        booking.setShow(show);
        booking.setTotalSeats(seats.size());
        booking.setTotalAmount(
                seats.stream().mapToDouble(Seat::getPrice).sum()
        );
        booking.setStatus("PENDING");

        Booking savedBooking = bookingRepository.save(booking);

        List<BookingSeat> bookingSeats = new ArrayList<>();

        for (Seat seat : seats) {
            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(savedBooking);
            bookingSeat.setSeat(seat);
            bookingSeats.add(bookingSeat);
        }

        bookingSeatRepository.saveAll(bookingSeats);

        return BookingMapper.toResponseDTO(savedBooking);
    }


    // 2. Get Booking By ID
    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + id));

        return BookingMapper.toResponseDTO(booking);
    }
    // 3. Get All Bookings
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream().map(BookingMapper::toResponseDTO).toList();
    }

    // 4. Get Bookings By User ID
    public List<BookingResponseDTO> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId)
                .stream().map(BookingMapper::toResponseDTO).toList();
    }

    // 5. Get Bookings By Status
    public List<BookingResponseDTO> getBookingsByStatus(String status) {
        return bookingRepository.findByStatusIgnoreCase(status)
                .stream().map(BookingMapper::toResponseDTO).toList();
    }

    // 6. Update Booking

    @Transactional
    public BookingResponseDTO updateBooking(Long id, BookingRequestDTO dto) {

        Booking existingBooking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + id));

        if (dto.getSeatIds() == null || dto.getSeatIds().isEmpty()) {
            throw new BusinessException("Please select at least one seat");
        }

        if (new HashSet<>(dto.getSeatIds()).size() != dto.getSeatIds().size()) {
            throw new BusinessException("Duplicate seat IDs are not allowed");
        }

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + dto.getUserId()));

        Show show = showRepository.findById(dto.getShowId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + dto.getShowId()));

        List<Seat> seats = seatRepository.findAllById(dto.getSeatIds());

        if (seats.size() != dto.getSeatIds().size()) {
            throw new ResourceNotFoundException("One or more seats not found");
        }

        for (Seat seat : seats) {
            if (!seat.getScreen().getId().equals(show.getScreen().getId())) {
                throw new BusinessException(
                        "Seat does not belong to this show's screen");
            }

            if (seat.getPrice() == null) {
                throw new BusinessException("Seat price is missing");
            }
        }

        List<BookingSeat> bookedSeats =
                bookingSeatRepository.findBookedSeatsForUpdate(
                        dto.getSeatIds(),
                        show.getId(),
                        List.of("PENDING", "CONFIRMED"),
                        id
                );

        if (!bookedSeats.isEmpty()) {
            throw new BusinessException("One or more seats are already booked");
        }

        bookingSeatRepository.deleteAll(
                bookingSeatRepository.findByBookingId(id)
        );

        existingBooking.setUser(user);
        existingBooking.setShow(show);
        existingBooking.setTotalSeats(seats.size());
        existingBooking.setTotalAmount(
                seats.stream().mapToDouble(Seat::getPrice).sum()
        );
        existingBooking.setStatus("PENDING");

        Booking savedBooking = bookingRepository.save(existingBooking);

        List<BookingSeat> bookingSeats = new ArrayList<>();

        for (Seat seat : seats) {
            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(savedBooking);
            bookingSeat.setSeat(seat);
            bookingSeats.add(bookingSeat);
        }

        bookingSeatRepository.saveAll(bookingSeats);

        return BookingMapper.toResponseDTO(savedBooking);
    }

    // 7. Delete Booking
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + id));

        bookingRepository.delete(booking);
    }
}
