package com.abdullah.e_ticaret.domain.basket.api;

import com.abdullah.e_ticaret.domain.basket.impl.Basket;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;

public interface BasketService {
    public BasketDto create(BasketDto dto);
    public BasketDto get(Long id); // Integer'dan Long'a değiştirildi
    public void delete(Long id); // Integer'dan Long'a değiştirildi
    public BasketDto addProduct(Long id, BasketProductDto dto); // Integer'dan Long'a değiştirildi
    Basket findBasketById(Long id); // long'dan Long'a ve parametre adı düzeltildi
    BasketDto getActiveBasketByUserId(Long userId);
    /** Sepetteki bir ürünün miktarını günceller. */
    BasketDto updateProductQuantity(Long userId, Long productId, int quantity);
    /** Sepetten bir ürünü tamamen kaldırır. */
    void removeProduct(Long userId, Long productId);
}