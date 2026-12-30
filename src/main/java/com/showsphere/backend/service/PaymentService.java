
package com.showsphere.backend.service;

import com.showsphere.backend.entity.Booking;
import com.showsphere.backend.entity.Payment;
import com.showsphere.backend.exception.ResourceNotFoundException;
import com.showsphere.backend.repository.BookingRepository;
import com.showsphere.backend.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import com.showsphere.backend.dto.PaymentRequestDTO;
import com.showsphere.backend.dto.PaymentResponseDTO;
import com.showsphere.backend.mapper.PaymentMapper;

import java.util.List;


    @Service
    public class PaymentService {

        private final PaymentRepository paymentRepository;
        private final BookingRepository bookingRepository;

        public PaymentService(PaymentRepository paymentRepository, BookingRepository bookingRepository) {
            this.paymentRepository = paymentRepository;
            this.bookingRepository = bookingRepository;
        }

        // 1. Create Payment
        public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {

            Booking booking = bookingRepository.findById(dto.getBookingId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Booking not found with id: " + dto.getBookingId()));

            Payment payment = PaymentMapper.toEntity(dto);

            payment.setBooking(booking);
            payment.setAmount(booking.getTotalAmount());
            payment.setPaymentStatus("PENDING");

            Payment savedPayment = paymentRepository.save(payment);

            return PaymentMapper.toResponseDTO(savedPayment);
        }
        // 2. Get Payment By ID
        public PaymentResponseDTO getPaymentById(Long id) {
            Payment payment = paymentRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Payment not found with id: " + id));

            return PaymentMapper.toResponseDTO(payment);
        }

        // 3. Get All Payments
        public List<PaymentResponseDTO> getAllPayments() {
            return paymentRepository.findAll()
                    .stream().map(PaymentMapper::toResponseDTO).toList();
        }

        // 4. Get Payment By Booking ID
        public PaymentResponseDTO getPaymentByBookingId(Long bookingId) {
            Payment payment = paymentRepository.findByBookingId(bookingId)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Payment not found for booking id: " + bookingId));

            return PaymentMapper.toResponseDTO(payment);
        }

        // 5. Get Payments By Status
        public List<PaymentResponseDTO> getPaymentsByStatus(String paymentStatus) {
            return paymentRepository.findByPaymentStatusIgnoreCase((paymentStatus))
                    .stream().map(PaymentMapper::toResponseDTO).toList();
        }

        // 6. Get Payment By Transaction ID
        public PaymentResponseDTO getPaymentByTransactionId(String transactionId) {
            Payment payment = paymentRepository.findByTransactionId(transactionId)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Payment not found with transaction id: " + transactionId));

            return PaymentMapper.toResponseDTO(payment);
        }
        // 7. Update Payment
        public PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto) {
            Payment existingPayment = paymentRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Payment not found with id: " + id));

            existingPayment.setPaymentMethod(dto.getPaymentMethod());

            Payment updatedPayment = paymentRepository.save(existingPayment);

            return PaymentMapper.toResponseDTO(updatedPayment);
        }

        // 8. Delete Payment
        public void deletePayment(Long id) {
            Payment payment = paymentRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Payment not found with id: " + id));

            paymentRepository.delete(payment);
        }
    }


