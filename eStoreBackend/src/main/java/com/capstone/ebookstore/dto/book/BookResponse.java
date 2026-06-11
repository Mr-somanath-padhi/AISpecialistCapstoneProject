package com.capstone.ebookstore.dto.book;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BookResponse {

    private Long id;

    private String title;

    private String author;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private String imageUrl;

    private String category;

    private String publisher;
}