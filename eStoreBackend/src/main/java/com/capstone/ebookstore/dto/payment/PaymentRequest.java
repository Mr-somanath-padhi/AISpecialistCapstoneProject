package com.capstone.ebookstore.dto.payment;

import lombok.Data;

@Data
public class PaymentRequest {

    private Long orderId;

    private String paymentType;
}