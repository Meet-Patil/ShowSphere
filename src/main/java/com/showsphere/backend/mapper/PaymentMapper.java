
package com.showsphere.backend.mapper;

import com.showsphere.backend.dto.PaymentRequestDTO;
import com.showsphere.backend.dto.PaymentResponseDTO;
import com.showsphere.backend.entity.Payment;

public class PaymentMapper {

    public static Payment toEntity(PaymentRequestDTO dto) {
        Payment payment = new Payment();

        payment.setPaymentMethod(dto.getPaymentMethod());

        return payment;
    }

    public static PaymentResponseDTO toResponseDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();

        dto.setId(payment.getId());
        dto.setBookingId(payment.getBooking().getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setPaymentStatus(payment.getPaymentStatus());
        dto.setTransactionId(payment.getTransactionId());
        dto.setPaymentTime(payment.getPaymentTime());

        return dto;
    }
}
