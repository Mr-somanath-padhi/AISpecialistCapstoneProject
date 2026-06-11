package com.capstone.ebookstore.dto.payment;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {

    private String transactionId;

    private String paymentStatus;

    private String paymentType;
}