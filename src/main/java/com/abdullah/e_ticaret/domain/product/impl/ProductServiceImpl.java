package com.abdullah.e_ticaret.domain.product.impl;

import com.abdullah.e_ticaret.domain.category.api.CategoryService;
import com.abdullah.e_ticaret.domain.category.impl.Category;
import com.abdullah.e_ticaret.domain.product.api.ProductDto;
import com.abdullah.e_ticaret.domain.product.api.ProductMapper;
import com.abdullah.e_ticaret.domain.product.api.ProductService;
import com.abdullah.e_ticaret.library.exaption.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository repository;

    @Autowired
    private ProductMapper mapper;

    @Autowired
    private CategoryService categoryService;

    @Override
    public ProductDto create(ProductDto dto) {
        Product product = mapper.toEntity(dto);
        if (dto.getCategoryId() != null) {
            Category category = categoryService.getCategoryEntityById(dto.getCategoryId());
            product.setCategory(category);
        }
        Product saved = repository.save(product);
        return mapper.toDto(saved);
    }

    @Override
    public ProductDto getProduct(Long id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new MyException("Product not found")));
    }

    @Override
    public ProductDto getProduct(Integer id) {
        if (id == null) {
            throw new MyException("Product ID cannot be null");
        }
        return getProduct(id.longValue());
    }

    @Override
    public void deleteProduct(ProductDto dto) {
        if (dto == null || dto.getId() == null) {
            throw new MyException("Product not found");
        }
        Product product = repository.findById(dto.getId())
                .orElseThrow(() -> new MyException("Product not found"));
        repository.delete(product);
    }

    @Override
    public ProductDto update(ProductDto dto) {
        if (dto.getId() == null) {
            throw new MyException("Product ID cannot be null");
        }
        Product existingProduct = repository.findById(dto.getId())
                .orElseThrow(() -> new MyException("Product not found"));
        existingProduct.setName(dto.getName());
        existingProduct.setDescription(dto.getDescription());
        existingProduct.setPrice(dto.getPrice());
        existingProduct.setImageUrl(dto.getImageUrl());
        if (dto.getCategoryId() != null) {
            Category category = categoryService.getCategoryEntityById(dto.getCategoryId());
            existingProduct.setCategory(category);
        }
        Product saved = repository.save(existingProduct);
        return mapper.toDto(saved);
    }

    @Override
    public List<ProductDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> searchProducts(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAll();
        }
        return repository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public Product findProductById(Long productId) {
        if (productId == null) {
            throw new IllegalArgumentException("The given id must not be null");
        }
        return repository.findById(productId)
                .orElseThrow(() -> new MyException("Product not found"));
    }

    public Product findProductById(Integer productId) {
        if (productId == null) {
            throw new IllegalArgumentException("The given id must not be null");
        }
        return findProductById(productId.longValue());
    }
}