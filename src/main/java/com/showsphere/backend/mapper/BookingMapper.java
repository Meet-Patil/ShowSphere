
    package com.showsphere.backend.mapper;

    import com.showsphere.backend.dto.BookingRequestDTO;
    import com.showsphere.backend.dto.BookingResponseDTO;
    import com.showsphere.backend.entity.Booking;

    public class BookingMapper {

        public static Booking toEntity(BookingRequestDTO dto) {

            Booking booking = new Booking();

            booking.setTotalSeats(
                    dto.getSeatIds() == null ? 0 : dto.getSeatIds().size()
            );

            booking.setStatus("PENDING");

            return booking;
        }
        public static BookingResponseDTO toResponseDTO(Booking booking) {
            return new BookingResponseDTO(
                    booking.getId(),
                    booking.getUser().getId(),
                    booking.getShow().getId(),
                    booking.getTotalSeats(),
                    booking.getTotalAmount(),
                    booking.getStatus(),
                    booking.getBookingTime()
            );
        }
    }
