package com.abdullah.e_ticaret.domain.basket.impl.basketproduct;

import com.abdullah.e_ticaret.domain.product.impl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BasketProductMapper {
    @Autowired
    @Lazy
    private ProductServiceImpl productService;

    public BasketProduct toEntity(BasketProductDto basketProductDto) {
        BasketProduct basketProduct = new BasketProduct();
        basketProduct.setId(basketProductDto.getId());
        basketProduct.setQuantity(basketProductDto.getQuantity());
        basketProduct.setTotalPrice(basketProductDto.getTotalPrice());
        if (basketProductDto.getProductId() != null) {
            basketProduct.setProduct(productService.findProductById(basketProductDto.getProductId()));
        }
        return basketProduct; // Basket burada ayarlanmayacak
    }

    public List<BasketProductDto> entitiesToDtos(List<BasketProduct> basketProductList) {
        return basketProductList.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public BasketProductDto toDto(BasketProduct basketProduct) {
        BasketProductDto dto = new BasketProductDto();
        dto.setId(basketProduct.getId());
        if (basketProduct.getBasket() != null) {
            dto.setBasketId(basketProduct.getBasket().getId());
        }
        if (basketProduct.getProduct() != null) {
            dto.setProductId(basketProduct.getProduct().getId());
        }
        dto.setQuantity(basketProduct.getQuantity());
        dto.setTotalPrice(basketProduct.getTotalPrice());
        return dto;
    }

    // Yeni eklenen metod
    public List<BasketProduct> dtosToEntities(List<BasketProductDto> basketProductDtos) {
        return basketProductDtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}