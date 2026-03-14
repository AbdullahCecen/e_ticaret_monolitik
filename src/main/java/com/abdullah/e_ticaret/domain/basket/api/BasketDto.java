package com.abdullah.e_ticaret.domain.basket.api;

import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import java.util.List;

/**
 * Alışveriş sepetini temsil eden DTO.
 */
@Data
public class BasketDto {
    private Long id;
    @NotNull(message = "Kullanıcı ID'si boş olamaz")
    private Integer userId; // Long'dan Integer'a değiştirildi
    private List<BasketProductDto> basketProductList;
    @PositiveOrZero(message = "Toplam fiyat sıfır veya pozitif olmalı")
    private double totalPrice;
}