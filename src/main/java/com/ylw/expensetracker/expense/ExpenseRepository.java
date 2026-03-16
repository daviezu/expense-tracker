package com.ylw.expensetracker.expense;

import com.ylw.expensetracker.common.repository.BaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends BaseRepository<Expense> {

    List<Expense> findByUserIdAndIsDeletedFalseOrderByExpenseDateDesc(
            Long userId
    );

    @Query(value = """
        SELECT * FROM expenses
        WHERE user_id = :userId
        AND is_deleted = false
        AND DATE_TRUNC('month', expense_date) =
            DATE_TRUNC('month', TO_DATE(:month, 'YYYY-MM'))
        ORDER BY expense_date DESC
        """, nativeQuery = true)
    List<Expense> findByUserIdAndMonth(
            @Param("userId") Long userId,
            @Param("month") String month
    );

    @Query(value = """
        SELECT COALESCE(SUM(amount), 0)
        FROM expenses
        WHERE user_id = :userId
        AND is_deleted = false
        AND DATE_TRUNC('month', expense_date) =
            DATE_TRUNC('month', TO_DATE(:month, 'YYYY-MM'))
        """, nativeQuery = true)
    Double findTotalByUserIdAndMonth(
            @Param("userId") Long userId,
            @Param("month") String month
    );

    @Query(value = """
        SELECT
            c.category_id,
            c.name AS category_name,
            SUM(e.amount) AS total_amount
        FROM expenses e
        JOIN categories c ON e.category_id = c.category_id
        WHERE e.user_id = :userId
        AND e.is_deleted = false
        AND DATE_TRUNC('month', e.expense_date) =
            DATE_TRUNC('month', TO_DATE(:month, 'YYYY-MM'))
        GROUP BY c.category_id, c.name
        ORDER BY total_amount DESC
        """, nativeQuery = true)
    List<Object[]> findMonthlySummaryByUserId(
            @Param("userId") Long userId,
            @Param("month") String month
    );

}