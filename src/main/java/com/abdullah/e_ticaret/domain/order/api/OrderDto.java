package com.abdullah.e_ticaret.domain.order.api;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderDto {
    private Long id;

    @NotNull(message = "User ID cannot be null")
    private Long userId;

    private double totalPrice;
    private String status;
    private List<OrderItemDto> items;
}