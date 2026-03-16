package com.ylw.expensetracker.category.dto;

import com.ylw.expensetracker.category.CategoryType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CategoryResponse {
    private Long id;
    private String name;
    private CategoryType type;
    private Boolean isDefault;
}