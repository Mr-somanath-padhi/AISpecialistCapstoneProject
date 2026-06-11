package com.capstone.ebookstore.controller;

import com.capstone.ebookstore.dto.order.*;
import com.capstone.ebookstore.security.CustomUserPrincipal;
import com.capstone.ebookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation
        .AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/buy-again/{id}")
    public void buyAgain(

            @AuthenticationPrincipal
            CustomUserPrincipal user,

            @PathVariable Long id){

        service.buyAgain(
                user.getUserId(),
                id
        );
    }

    @PostMapping("/place")
    public OrderResponse placeOrder(

            @AuthenticationPrincipal
            CustomUserPrincipal user,

            @RequestBody
            PlaceOrderRequest request){

        return service.placeOrder(

                user.getUserId(),

                request.getRewardPointsToRedeem()

        );
    }

    @GetMapping("/history")
    public List<OrderResponse>
    history(

            @AuthenticationPrincipal
            CustomUserPrincipal user){

        return service.history(
                user.getUserId()
        );
    }
}