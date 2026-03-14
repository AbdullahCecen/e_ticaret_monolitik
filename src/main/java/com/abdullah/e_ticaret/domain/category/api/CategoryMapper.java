package com.abdullah.e_ticaret.domain.category.api;

import com.abdullah.e_ticaret.domain.category.impl.Category;
import com.abdullah.e_ticaret.domain.category.web.CategoryRequest;
import com.abdullah.e_ticaret.domain.category.web.CategoryResponse;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapper {
    public CategoryDto toDto(Category category) {
        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());

        if (category.getProducts() != null && !category.getProducts().isEmpty()) {
            List<Long> productIds = category.getProducts().stream()
                    .map(Product::getId)
                    .collect(Collectors.toList()); // .reversed() kaldırıldı
            dto.setProductIds(productIds);
        }

        return dto;
    }

    public Category toEntity(CategoryDto dto) {
        Category category = new Category();
        category.setId(dto.getId());
        category.setName(dto.getName());
        return category;
    }

    public CategoryDto toDto(CategoryRequest request) {
        CategoryDto dto = new CategoryDto();
        dto.setName(request.getName());
        dto.setProductIds(request.getProductIds());
        return dto;
    }

    public CategoryResponse toResponse(CategoryDto dto) {
        CategoryResponse response = new CategoryResponse();
        response.setId(dto.getId());
        response.setName(dto.getName());
        response.setProductIds(dto.getProductIds());
        return response;
    }

    public List<CategoryResponse> toResponses(List<CategoryDto> dtoList) {
        return dtoList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}