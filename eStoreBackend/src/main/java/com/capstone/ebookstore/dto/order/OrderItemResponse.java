package com.capstone.ebookstore.dto.order;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderItemResponse {

    private String title;

    private Integer quantity;

    private BigDecimal price;
}