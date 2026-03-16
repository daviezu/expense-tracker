package com.ylw.expensetracker.category;

import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.category.dto.CategoryRequest;
import com.ylw.expensetracker.category.dto.CategoryResponse;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.user.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@Transactional
public class CategoryService extends BaseService<Category> {

    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final CategoryMapper categoryMapper;

    public CategoryService(
            CategoryRepository categoryRepository,
            UserService userService,
            CategoryMapper categoryMapper) {
        super(categoryRepository, ErrorCode.CATEGORY_NOT_FOUND);
        this.categoryRepository = categoryRepository;
        this.userService = userService;
        this.categoryMapper = categoryMapper;
    }

    public List<CategoryResponse> findAvailableCategories(Long userId) {
        log.info("Finding available categories for user : {}", userId);
        return categoryRepository
                .findAvailableCategories(userId)
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    public CategoryResponse createCustomCategory(
            Long userId, CategoryRequest request) {
        log.info("Creating custom category for user : {}", userId);
        if (categoryRepository
                .existsByUser_IdAndNameIgnoreCaseAndIsDeletedFalse(
                        userId, request.getName())) {
            throw new BusinessException(
                    ErrorCode.CATEGORY_ALREADY_EXISTS, request.getName()
            );
        }
        User user = userService.findById(userId);
        Category category = categoryMapper.toEntity(request);
        category.setUser(user);
        category.setIsDefault(false);
        category.setIsDeleted(false);
        return categoryMapper.toResponse(save(category));
    }

    public CategoryResponse updateCategory(
            Long id, Long userId, CategoryRequest request) {
        log.info("Updating category id : {} for user : {}", id, userId);
        Category existing = findById(id);

        if (existing.getIsDefault()) {
            throw new BusinessException(ErrorCode.DEFAULT_CATEGORY_DELETE);
        }

        validateOwnership(existing, userId);
        existing.setName(request.getName());
        return categoryMapper.toResponse(save(existing));
    }

    public void deleteCategory(Long id, Long userId) {
        log.info("Deleting category id : {} for user : {}", id, userId);
        Category existing = findById(id);

        if (existing.getIsDefault()) {
            throw new BusinessException(ErrorCode.DEFAULT_CATEGORY_DELETE);
        }

        validateOwnership(existing, userId);
        existing.setIsDeleted(true);
        save(existing);
    }
}