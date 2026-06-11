package com.capstone.ebookstore.dto.cart;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CartResponse {

    private Long cartItemId;

    private Long bookId;

    private String title;

    private String imageUrl;

    private Integer quantity;

    private BigDecimal price;

    private BigDecimal lineTotal;
}