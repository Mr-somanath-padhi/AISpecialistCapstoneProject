package com.capstone.ebookstore.dto.order;

import lombok.Data;

@Data
public class PlaceOrderRequest {

    private Long addressId;

    private Integer rewardPointsToRedeem;
}