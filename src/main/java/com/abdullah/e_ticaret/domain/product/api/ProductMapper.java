package com.abdullah.e_ticaret.domain.product.api;

import com.abdullah.e_ticaret.domain.category.impl.Category;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import com.abdullah.e_ticaret.domain.product.web.ProductRequest;
import com.abdullah.e_ticaret.domain.product.web.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setImageUrl(product.getImageUrl());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getName());
        }

        return dto;
    }

    public ProductDto toDto(ProductRequest request) {
        ProductDto dto = new ProductDto();
        dto.setName(request.getName());
        dto.setCategoryId(Long.valueOf(request.getCategoryId())); // ✅ artık Long
        dto.setPrice(request.getPrice());
        dto.setDescription(request.getDescription());
        dto.setImageUrl(request.getImageUrl());
        return dto;
    }

    public ProductResponse toResponse(ProductDto dto) {
        ProductResponse response = new ProductResponse();
        response.setId(dto.getId());
        response.setName(dto.getName());
        response.setDescription(dto.getDescription());
        response.setPrice(dto.getPrice());
        response.setImageUrl(dto.getImageUrl());
        response.setCategoryId((long) Math.toIntExact(dto.getCategoryId()));
        response.setCategoryName(dto.getCategoryName());
        return response;
    }

    public Product toEntity(ProductDto dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setImageUrl(dto.getImageUrl());
        product.setDescription(dto.getDescription());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        if (dto.getCategoryId() != null) {
            Category category = new Category();
            category.setId(dto.getCategoryId()); // ✅ Long olarak set ediliyor
            product.setCategory(category);
        }

        return product;
    }
}
