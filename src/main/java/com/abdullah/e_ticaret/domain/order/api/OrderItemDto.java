package com.abdullah.e_ticaret.domain.order.api;

import lombok.Data;

@Data
public class OrderItemDto {
    private Long id;
    private Long productId;
    private int quantity;
    private double totalPrice;
}