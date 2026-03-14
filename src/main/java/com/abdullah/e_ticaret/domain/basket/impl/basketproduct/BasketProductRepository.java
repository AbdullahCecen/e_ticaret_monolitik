package com.abdullah.e_ticaret.domain.basket.impl.basketproduct;

// BasketProductRepository.java

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional; // Optional kullanmak daha güvenlidir.

public interface BasketProductRepository extends JpaRepository<BasketProduct, Long> {
    // Doğru ve güvenilir metot budur.
    // Bu metot, belirli bir sepetteki belirli bir ürünü arar ve tekil sonuç bekler.
    Optional<BasketProduct> findByProductIdAndBasketId(Long productId, Long basketId);
}