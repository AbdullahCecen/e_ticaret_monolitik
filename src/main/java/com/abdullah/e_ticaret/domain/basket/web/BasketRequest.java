package com.abdullah.e_ticaret.domain.basket.web;

import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import lombok.Data;

import java.util.List;

@Data
public class BasketRequest {
    private Integer id;
    private Integer userId;
    private List<BasketProductDto> basketProductList;
    private double totalPrice;
    private Long productId;
}