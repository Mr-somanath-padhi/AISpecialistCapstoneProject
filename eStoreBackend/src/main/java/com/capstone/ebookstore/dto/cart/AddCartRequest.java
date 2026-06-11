package com.capstone.ebookstore.dto.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddCartRequest {

    @NotNull
    private Long bookId;

    @Min(1)
    private Integer quantity;
}