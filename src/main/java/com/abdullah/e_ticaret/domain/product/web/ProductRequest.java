package com.abdullah.e_ticaret.domain.product.web;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private Long categoryId;  // ✅ Integer yerine Long
}
