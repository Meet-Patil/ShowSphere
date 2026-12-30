
package com.showsphere.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingSeatRequestDTO {

    @NotNull
    @Positive
    private Long bookingId;

    @NotNull
    @Positive
    private Long seatId;

    public BookingSeatRequestDTO() {
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getSeatId() {
        return seatId;
    }

    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }
}
