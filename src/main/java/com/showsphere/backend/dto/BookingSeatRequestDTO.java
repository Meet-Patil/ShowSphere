
package com.showsphere.backend.dto;

public class BookingSeatRequestDTO {

    private Long bookingId;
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
