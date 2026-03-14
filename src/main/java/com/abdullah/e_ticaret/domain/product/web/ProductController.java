package com.abdullah.e_ticaret.domain.product.web;


import com.abdullah.e_ticaret.domain.product.api.ProductDto;
import com.abdullah.e_ticaret.domain.product.api.ProductMapper;
import com.abdullah.e_ticaret.domain.product.api.ProductService;
import com.abdullah.e_ticaret.library.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService service;
    @Autowired
    private ProductMapper mapper;

    @PostMapping
    public ProductResponse create(@RequestBody ProductRequest request) {
        ProductDto dto = service.create(mapper.toDto(request));
        return mapper.toResponse(dto);
    }
    @DeleteMapping("/{id}")
    public BaseResponse<Void> delete(@PathVariable Long id) {
        ProductDto dto = service.getProduct(id);
        service.deleteProduct(dto);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(200);
        response.setMessage("Product deleted.");
        return response;


    }
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @RequestBody ProductRequest request) {
        ProductDto dto = mapper.toDto(request);
        dto.setId(id);
        ProductDto updated = service.update(dto);
        return mapper.toResponse(updated);
    }
    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable Long id) {
        ProductDto dto = service.getProduct(id);
        return mapper.toResponse(dto);
    }
    @GetMapping
    public List<ProductResponse> getAll() {
        return service.getAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}
