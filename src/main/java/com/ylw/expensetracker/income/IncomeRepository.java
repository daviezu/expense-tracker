package com.ylw.expensetracker.income;

import com.ylw.expensetracker.common.repository.BaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface IncomeRepository extends BaseRepository<Income> {

    List<Income> findByUser_IdAndIsDeletedFalseOrderByIncomeDateDesc(
            Long userId
    );

    @Query(value = """
        SELECT * FROM incomes
        WHERE user_id = :userId
        AND is_deleted = false
        AND DATE_TRUNC('month', income_date) =
            DATE_TRUNC('month', TO_DATE(:month, 'YYYY-MM'))
        ORDER BY income_date DESC
        """, nativeQuery = true)
    List<Income> findByUserIdAndMonth(
            @Param("userId") Long userId,
            @Param("month") String month
    );

    @Query(value = """
        SELECT COALESCE(SUM(amount), 0)
        FROM incomes
        WHERE user_id = :userId
        AND is_deleted = false
        AND DATE_TRUNC('month', income_date) =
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
            SUM(i.amount) AS total_amount
        FROM incomes i
        JOIN categories c ON i.category_id = c.category_id
        WHERE i.user_id = :userId
        AND i.is_deleted = false
        AND DATE_TRUNC('month', i.income_date) =
            DATE_TRUNC('month', TO_DATE(:month, 'YYYY-MM'))
        GROUP BY c.category_id, c.name
        ORDER BY total_amount DESC
        """, nativeQuery = true)
    List<Object[]> findMonthlySummaryByUserId(
            @Param("userId") Long userId,
            @Param("month") String month
    );
}