
package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.SeatRequestDTO;
import com.cfs.BookMyShowBE.dto.SeatResponseDTO;
import com.cfs.BookMyShowBE.entity.Seat;

public class SeatMapper {

    public static Seat toEntity(SeatRequestDTO dto) {
        Seat seat = new Seat();

        seat.setSeatNumber(dto.getSeatNumber());
        seat.setSeatType(dto.getSeatType());
        seat.setPrice(dto.getPrice());

        return seat;
    }

    public static SeatResponseDTO toResponseDTO(Seat seat) {
        return new SeatResponseDTO(
                seat.getId(),
                seat.getSeatNumber(),
                seat.getSeatType(),
                seat.getPrice(),
                seat.getScreen().getId()
        );
    }
}
