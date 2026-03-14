package com.abdullah.e_ticaret.domain.basket.api;

import com.abdullah.e_ticaret.domain.basket.impl.Basket;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProduct;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductMapper;
import com.abdullah.e_ticaret.domain.basket.web.BasketRequest;
import com.abdullah.e_ticaret.domain.basket.web.BasketResponse;
import com.abdullah.e_ticaret.domain.user.api.UserService;
import com.abdullah.e_ticaret.domain.user.impl.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BasketMapper {
    @Autowired
    private UserService userService;
    @Autowired
    private BasketProductMapper basketProductMapper;

    public BasketDto toDto(Basket basket) {
        if (userService == null) {
            throw new IllegalStateException("UserService is not properly injected");
        }
        BasketDto dto = new BasketDto();
        dto.setId(basket.getId());
        dto.setUserId(basket.getUser() != null ? basket.getUser().getId() : null); // Integer olarak uyumlu
        dto.setTotalPrice(basket.getTotalPrice());
        if (basket.getBasketProductList() != null) {
            dto.setBasketProductList(basketProductMapper.entitiesToDtos(basket.getBasketProductList()));
        } else {
            dto.setBasketProductList(Collections.emptyList());
        }
        return dto;
    }

    public List<BasketResponse> dtoToResponses(List<BasketDto> basketDtoList) {
        return basketDtoList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public BasketResponse toResponse(BasketDto dto) {
        BasketResponse response = new BasketResponse();
        response.setId(dto.getId()); // Yeni eklenen id ataması
        response.setTotalPrice(dto.getTotalPrice());
        response.setUserId(dto.getUserId()); // Integer olarak uyumlu
        response.setProductList(dto.getBasketProductList());
        return response;
    }

    public BasketDto toDto(BasketRequest request) {
        BasketDto dto = new BasketDto();
        dto.setUserId(request.getUserId());
        return dto;
    }

    public Basket dtoToEntity(BasketDto dto) {
        if (userService == null) {
            throw new IllegalStateException("UserService is not properly injected");
        }
        Basket basket = new Basket();
        basket.setTotalPrice(dto.getTotalPrice());
        if (dto.getUserId() == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        User user = userService.findUserById(dto.getUserId()); // 65. satır
        if (user == null) {
            throw new IllegalArgumentException("User not found for ID: " + dto.getUserId());
        }
        basket.setUser(user); // Null kontrolü ile hata önlendi
        if (dto.getBasketProductList() != null) {
            List<BasketProduct> products = basketProductMapper.dtosToEntities(dto.getBasketProductList());
            for (BasketProduct product : products) {
                product.setBasket(basket);
            }
            basket.setBasketProductList(products);
        } else {
            basket.setBasketProductList(Collections.emptyList());
        }
        return basket;
    }

    public BasketProductDto toBasketProductDto(BasketRequest request) {
        BasketProductDto dto = new BasketProductDto();
        dto.setProductId(request.getProductId());
        dto.setQuantity(1);
        return dto;
    }
}