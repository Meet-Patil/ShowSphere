package com.showsphere.backend.repository;

import com.showsphere.backend.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookingSeatRepository  extends JpaRepository<BookingSeat,Long> {
    List<BookingSeat> findByBookingId(Long bookingId);
    List<BookingSeat> findBySeatId(Long seatId);

    @Query("SELECT bs FROM BookingSeat bs WHERE bs.seat.id IN :seatIds AND bs.booking.show.id = :showId AND bs.booking.status IN :statuses")
    List<BookingSeat> findBookedSeats(
            List<Long> seatIds,
            Long showId,
            List<String> statuses
    );

    @Query("SELECT bs FROM BookingSeat bs WHERE bs.seat.id IN :seatIds AND bs.booking.show.id = :showId AND bs.booking.status IN :statuses AND bs.booking.id <> :bookingId")
    List<BookingSeat> findBookedSeatsForUpdate(
            List<Long> seatIds,
            Long showId,
            List<String> statuses,
            Long bookingId
    );

}
