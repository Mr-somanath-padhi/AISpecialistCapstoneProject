package com.capstone.ebookstore.controller;

import com.capstone.ebookstore.dto.payment.*;
import com.capstone.ebookstore.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping("/process")
    public PaymentResponse process(

            @RequestBody
            PaymentRequest request){

        return service.process(request);
    }
}