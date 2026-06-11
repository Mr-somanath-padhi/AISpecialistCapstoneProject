package com.capstone.ebookstore.controller;

import com.capstone.ebookstore.dto.cart.*;
import com.capstone.ebookstore.security.CustomUserPrincipal;
import com.capstone.ebookstore.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation
        .AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(
        origins = "http://localhost:4200"
)
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public void addToCart(

            @AuthenticationPrincipal
            CustomUserPrincipal user,

            @Valid
            @RequestBody
            AddCartRequest request) {

        cartService.addToCart(
                user.getUserId(),
                request
        );
    }

    @GetMapping
    public List<CartResponse> getCart(

            @AuthenticationPrincipal
            CustomUserPrincipal user) {

        return cartService.getCart(
                user.getUserId()
        );
    }

    @PutMapping("/update")
    public void updateQuantity(

            @Valid
            @RequestBody
            UpdateCartRequest request) {

        cartService.updateQuantity(
                request
        );
    }

    @DeleteMapping("/{id}")
    public void remove(

            @PathVariable Long id) {

        cartService.removeItem(id);
    }
}