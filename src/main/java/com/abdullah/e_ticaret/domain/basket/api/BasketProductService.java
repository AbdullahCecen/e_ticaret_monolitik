package com.abdullah.e_ticaret.domain.basket.api;

import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProduct;
import java.util.Optional;

public interface BasketProductService {
    /**
     * Belirli bir sepetteki, belirli bir ürünü bulur.
     * @param productId Aranacak ürünün kimliği
     * @param basketId  Aranacak sepetin kimliği
     * @return Bulunursa BasketProduct nesnesi, bulunamazsa boş bir Optional döner.
     */
    Optional<BasketProduct> findByProductIdAndBasketId(Long productId, Long basketId);

}