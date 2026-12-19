package com.showsphere.backend.repository;

import com.showsphere.backend.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository  extends JpaRepository<Seat,Long> {

    List<Seat> findByScreenId(Long screenId);

    List<Seat> findBySeatTypeIgnoreCase(String seatType);

    List<Seat> findByScreenIdAndSeatTypeIgnoreCase(Long screenId, String seatType);
}
