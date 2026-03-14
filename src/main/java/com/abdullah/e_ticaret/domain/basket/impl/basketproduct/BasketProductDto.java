package com.abdullah.e_ticaret.domain.basket.impl.basketproduct;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BasketProductDto {
    private Long id;
    @NotNull(message = "Product ID cannot be null")
    private Long productId;
    @Positive(message = "Quantity must be positive")
    private int quantity;
    @PositiveOrZero(message = "Total price must be zero or positive")
    private double totalPrice;

    public void setBasketId(Long id) {

    }
}