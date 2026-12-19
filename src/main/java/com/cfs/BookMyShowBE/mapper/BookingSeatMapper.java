
package com.cfs.BookMyShowBE.mapper;

import com.cfs.BookMyShowBE.dto.BookingSeatRequestDTO;
import com.cfs.BookMyShowBE.dto.BookingSeatResponseDTO;
import com.cfs.BookMyShowBE.entity.BookingSeat;

    public class BookingSeatMapper {

        public static BookingSeat toEntity(BookingSeatRequestDTO dto) {
            BookingSeat bookingSeat = new BookingSeat();

            return bookingSeat;
        }

        public static BookingSeatResponseDTO toResponseDTO(BookingSeat bookingSeat) {
            return new BookingSeatResponseDTO(
                    bookingSeat.getId(),
                    bookingSeat.getBooking().getId(),
                    bookingSeat.getSeat().getId()
            );
        }
    }
