package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.payment.*;
import com.capstone.ebookstore.entity.*;
import com.capstone.ebookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public PaymentResponse process(
            PaymentRequest request){

        Order order =
                orderRepository.findById(
                        request.getOrderId()
                )
                        .orElseThrow();

        Payment payment =
                Payment.builder()

                        .order(order)

                        .paymentDate(
                                LocalDateTime.now()
                        )

                        .paymentType(
                                request.getPaymentType()
                        )

                        .paymentStatus(
                                "SUCCESS"
                        )

                        .transactionId(
                                UUID.randomUUID()
                                        .toString()
                        )

                        .build();

        paymentRepository.save(payment);

        order.setStatus(
                OrderStatus.PAID
        );

        orderRepository.save(order);

        return PaymentResponse.builder()

                .paymentType(
                        payment.getPaymentType()
                )

                .paymentStatus(
                        payment.getPaymentStatus()
                )

                .transactionId(
                        payment.getTransactionId()
                )

                .build();
    }
}