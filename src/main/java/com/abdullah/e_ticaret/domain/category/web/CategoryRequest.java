package com.abdullah.e_ticaret.domain.category.web;

import lombok.Data;

import java.util.List;

@Data
public class CategoryRequest {
    private String name;
    private List<Long> productIds;

}
