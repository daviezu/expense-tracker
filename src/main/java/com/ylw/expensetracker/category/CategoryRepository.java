package com.ylw.expensetracker.category;

import com.ylw.expensetracker.common.repository.BaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends BaseRepository<Category> {
    @Query(value = """
            SELECT COUNT(*) > 0 FROM categories
            WHERE user_id = :userId
            AND LOWER(name) = LOWER(:name)
            AND is_deleted = false
            """, nativeQuery = true)
    boolean existsByUser_IdAndNameIgnoreCaseAndIsDeletedFalse(
            @Param("userId") Long userId,
            @Param("name") String name
    );

    @Query(value = """
            SELECT * FROM categories
            WHERE (user_id IS NULL OR user_id = :userId)
            AND is_deleted = false
            ORDER BY is_default DESC, name ASC
            """, nativeQuery = true)
    List<Category> findAvailableCategories(
            @Param("userId") Long userId
    );

}