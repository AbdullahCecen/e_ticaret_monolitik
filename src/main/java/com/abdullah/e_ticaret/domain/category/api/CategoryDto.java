package com.abdullah.e_ticaret.domain.category.api;

import lombok.Data;

import java.util.List;

@Data
public class CategoryDto {
    private Long id; // Integer'dan Long'a değiştirildi
    private String name;
    private List<Long> productIds; // List<Integer> yerine List<Long>
}