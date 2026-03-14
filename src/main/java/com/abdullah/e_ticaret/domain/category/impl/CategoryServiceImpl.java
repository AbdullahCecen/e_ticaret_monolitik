package com.abdullah.e_ticaret.domain.category.impl;

import com.abdullah.e_ticaret.domain.category.api.CategoryDto;
import com.abdullah.e_ticaret.domain.category.api.CategoryMapper;
import com.abdullah.e_ticaret.domain.category.api.CategoryService;
import com.abdullah.e_ticaret.library.exaption.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository repository;
    @Autowired
    private CategoryMapper mapper;

    @Override
    public CategoryDto create(CategoryDto dto) {
        Category category = mapper.toEntity(dto);
        Category saved = repository.save(category);
        return mapper.toDto(saved);
    }

    @Override
    public CategoryDto getCategory(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new MyException("Category not found"));
        return mapper.toDto(category);
    }

    @Override
    public void deleteCategory(CategoryDto dto) {
        if (dto == null || dto.getId() == null) {
            throw new MyException("Category not found");
        }
        Category category = repository.findById(dto.getId())
                .orElseThrow(() -> new MyException("Category not found"));
        repository.delete(category);
    }

    @Override
    public CategoryDto update(CategoryDto dto) {
        if (dto.getId() == null) {
            throw new MyException("Category ID is required for update");
        }

        Category existing = repository.findById(dto.getId())
                .orElseThrow(() -> new MyException("Category not found"));
        existing.setName(dto.getName());
        Category saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    @Override
    public List<CategoryDto> findAllByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new MyException("Geçerli kategori ID'leri sağlanmalı");
        }
        return repository.findAllById(ids).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CategoryDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Category getCategoryEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new MyException("Category not found"));
    }
}