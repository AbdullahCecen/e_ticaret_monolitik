package com.abdullah.e_ticaret.domain.basket.web;

import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import lombok.Data;

import java.util.List;

@Data
public class BasketResponse {
    private Long id; // Eklenen id alanı, Basket.id ile uyumlu
    private Integer userId;
    private List<BasketProductDto> productList;
    private double totalPrice;
}