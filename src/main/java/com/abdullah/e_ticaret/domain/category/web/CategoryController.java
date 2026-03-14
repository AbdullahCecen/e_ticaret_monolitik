package com.abdullah.e_ticaret.domain.category.web;

import com.abdullah.e_ticaret.domain.category.api.CategoryDto;
import com.abdullah.e_ticaret.domain.category.api.CategoryMapper;
import com.abdullah.e_ticaret.domain.category.api.CategoryService;
import com.abdullah.e_ticaret.library.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService service;
    @Autowired
    private CategoryMapper mapper;

    @PostMapping
    public CategoryResponse create(@RequestBody CategoryRequest request) {
        CategoryDto dto = service.create(mapper.toDto(request));
        return mapper.toResponse(dto);
    }


    @GetMapping("/{id}")
    public CategoryResponse get(@PathVariable Long id) {
        CategoryDto dto = service.getCategory(id);
        return mapper.toResponse(dto);
    }

    @DeleteMapping("/{id}")
    public BaseResponse<Void> delete(@PathVariable Long id) {
        CategoryDto dto = service.getCategory(id);
        service.deleteCategory(dto);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(200);
        response.setMessage("Category deleted.");
        return response;
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable Long id, @RequestBody CategoryRequest request) {
        CategoryDto dto = mapper.toDto(request);
        dto.setId(id);
        CategoryDto updated = service.update(dto);
        return mapper.toResponse(updated);
    }
    @GetMapping
    public List<CategoryResponse> getAll() {
        return mapper.toResponses(service.getAll());

    }
}
