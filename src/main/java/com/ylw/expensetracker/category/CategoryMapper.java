package com.ylw.expensetracker.category;

import com.ylw.expensetracker.category.dto.CategoryRequest;
import com.ylw.expensetracker.category.dto.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category category);
}