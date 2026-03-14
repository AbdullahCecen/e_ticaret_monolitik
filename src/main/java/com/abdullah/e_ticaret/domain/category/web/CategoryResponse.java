package com.abdullah.e_ticaret.domain.category.web;

import lombok.Data;

import java.util.List;

@Data
public class CategoryResponse {
    private Long id; // Integer'dan Long'a değiştirildi
    private String name;
    private List<Long> productIds; // List<Integer> yerine List<Long>
}