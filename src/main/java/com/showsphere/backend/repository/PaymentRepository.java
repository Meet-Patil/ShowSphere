package com.showsphere.backend.repository;

import com.showsphere.backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository  extends JpaRepository<Payment,Long> {
    Optional<Payment> findByBookingId(Long id);
    List<Payment> findByPaymentStatusIgnoreCase(String id);
    Optional<Payment> findByTransactionId(String transaction);
}
