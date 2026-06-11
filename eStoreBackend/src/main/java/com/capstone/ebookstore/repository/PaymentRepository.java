package com.capstone.ebookstore.repository;

import com.capstone.ebookstore.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    Optional<Payment>
    findByOrderId(Long orderId);

}