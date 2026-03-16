package com.ylw.expensetracker.category;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.category.dto.CategoryRequest;
import com.ylw.expensetracker.category.dto.CategoryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> findAvailable(
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        categoryService.findAvailableCategories(userId))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(
            @CurrentUser Long userId,
            @Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Category created successfully",
                        categoryService.createCustomCategory(userId, request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> update(
            @PathVariable Long id,
            @CurrentUser Long userId,
            @Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Category updated successfully",
                        categoryService.updateCategory(id, userId, request))
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        categoryService.deleteCategory(id, userId);
        return ResponseEntity.ok(
                ApiResponse.success("Category deleted successfully", null)
        );
    }
}