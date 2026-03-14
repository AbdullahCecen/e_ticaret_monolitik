package com.abdullah.e_ticaret.domain.product.api;

import java.util.List;

public interface ProductService {
    ProductDto create(ProductDto dto);

    ProductDto getProduct(Integer id);

    ProductDto getProduct(Long id);

    void deleteProduct(ProductDto dto);

    ProductDto update(ProductDto dto);

    List<ProductDto> getAll();

    List<ProductDto> searchProducts(String keyword);


}
