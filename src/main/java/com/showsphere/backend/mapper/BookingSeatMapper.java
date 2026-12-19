
package com.showsphere.backend.mapper;

import com.showsphere.backend.dto.BookingSeatRequestDTO;
import com.showsphere.backend.dto.BookingSeatResponseDTO;
import com.showsphere.backend.entity.BookingSeat;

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
