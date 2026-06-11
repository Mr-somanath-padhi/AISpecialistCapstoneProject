package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.cart.*;
import com.capstone.ebookstore.entity.*;
import com.capstone.ebookstore.exception.ResourceNotFoundException;
import com.capstone.ebookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public void addToCart(
            Long userId,
            AddCartRequest request) {

        Book book =
                bookRepository.findById(
                        request.getBookId()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found"
                        ));

        User user =
                userRepository.findById(userId)
                        .orElseThrow();

        CartItem item =
                cartRepository
                        .findByUserIdAndBookId(
                                userId,
                                request.getBookId()
                        )
                        .orElse(null);

        if(item == null) {

            item = CartItem.builder()
                    .book(book)
                    .user(user)
                    .quantity(
                            request.getQuantity()
                    )
                    .build();

        } else {

            item.setQuantity(
                    item.getQuantity()
                            + request.getQuantity()
            );
        }

        cartRepository.save(item);
    }

    public List<CartResponse> getCart(
            Long userId) {

        return cartRepository
                .findByUserId(userId)
                .stream()
                .map(item ->

                        CartResponse.builder()

                                .cartItemId(
                                        item.getId()
                                )

                                .bookId(
                                        item.getBook()
                                                .getId()
                                )

                                .title(
                                        item.getBook()
                                                .getTitle()
                                )

                                .imageUrl(
                                        item.getBook()
                                                .getImageUrl()
                                )

                                .quantity(
                                        item.getQuantity()
                                )

                                .price(
                                        item.getBook()
                                                .getPrice()
                                )

                                .lineTotal(
                                        item.getBook()
                                                .getPrice()
                                                .multiply(
                                                        BigDecimal.valueOf(
                                                                item.getQuantity()
                                                        )
                                                )
                                )

                                .build()

                )
                .toList();
    }

    public void updateQuantity(
            UpdateCartRequest request) {

        CartItem item =
                cartRepository
                        .findById(
                                request.getCartItemId()
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Cart item not found"
                                ));

        item.setQuantity(
                request.getQuantity()
        );

        cartRepository.save(item);
    }

    public void removeItem(
            Long cartItemId) {

        cartRepository.deleteById(
                cartItemId
        );
    }
}