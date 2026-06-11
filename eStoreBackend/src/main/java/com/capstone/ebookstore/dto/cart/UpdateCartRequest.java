package com.capstone.ebookstore.dto.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCartRequest {

    @NotNull
    private Long cartItemId;

    @Min(1)
    private Integer quantity;
}