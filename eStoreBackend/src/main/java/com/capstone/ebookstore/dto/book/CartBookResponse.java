package com.capstone.ebookstore.dto.book;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CartBookResponse {

    private Long id;

    private String title;

    private String imageUrl;

    private BigDecimal price;
}