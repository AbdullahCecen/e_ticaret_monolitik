package com.abdullah.e_ticaret.domain.basket.impl.basketproduct;

import com.abdullah.e_ticaret.domain.basket.api.BasketProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional; // Optional sınıfını import etmeyi unutmayın

@Service
public class BasketProductServiceImpl implements BasketProductService {

    @Autowired
    private BasketProductRepository repository;

    @Override
    public Optional<BasketProduct> findByProductIdAndBasketId(Long productId, Long basketId) {
        // Repository metodunun da Optional dönmesi gerektiğini varsayarak
        return repository.findByProductIdAndBasketId(productId, basketId);
    }
}