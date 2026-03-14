package com.abdullah.e_ticaret.domain.product.web;

import com.abdullah.e_ticaret.library.response.BaseResponse;
import lombok.Data;

@Data
public class ProductResponse extends BaseResponse {
    private Long id;
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private Long categoryId;     // ✅ Integer yerine Long
    private String categoryName;
}
