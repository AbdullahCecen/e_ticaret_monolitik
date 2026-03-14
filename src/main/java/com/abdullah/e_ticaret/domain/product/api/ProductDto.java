package com.abdullah.e_ticaret.domain.product.api;

import lombok.Data;

@Data
public class ProductDto {
    private Long id;              // ✅ Long olarak bırakıldı
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private Long categoryId;      // ✅ Integer yerine Long yapıldı
    private String categoryName;
}
