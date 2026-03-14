package com.abdullah.e_ticaret.domain.category.api;

import com.abdullah.e_ticaret.domain.category.impl.Category;

import java.util.List;

public interface CategoryService {
    CategoryDto create(CategoryDto dto);

    CategoryDto getCategory(Long id);

    void deleteCategory(CategoryDto dto);

    CategoryDto update(CategoryDto dto);

    List<CategoryDto> findAllByIds(List<Long> ids);

    List<CategoryDto> getAll();

    Category getCategoryEntityById(Long id);
}
