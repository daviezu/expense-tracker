package com.ylw.expensetracker.report;

import com.ylw.expensetracker.expense.ExpenseService;
import com.ylw.expensetracker.income.IncomeService;
import com.ylw.expensetracker.report.dto.MonthlySummaryResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class ReportService {

    private final ExpenseService expenseService;
    private final IncomeService incomeService;
    private final ReportMapper reportMapper;

    public ReportService(
            ExpenseService expenseService,
            IncomeService incomeService,
            ReportMapper reportMapper) {
        this.expenseService = expenseService;
        this.incomeService = incomeService;
        this.reportMapper = reportMapper;
    }

    public MonthlySummaryResponse getMonthlySummary(
            Long userId, String month) {
        log.info("Getting monthly summary for user : {}, month : {}",
                userId, month);

        Double totalExpense = expenseService.getTotalByMonth(userId, month);
        Double totalIncome = incomeService.getTotalByMonth(userId, month);
        Double netBalance = totalIncome - totalExpense;

        Map<String, Double> expenseByCategory = expenseService
                .getMonthlySummaryByCategory(userId, month);
        Map<String, Double> incomeByCategory = incomeService
                .getMonthlySummaryByCategory(userId, month);

        Map<String, Double> expensePercentage = expenseByCategory
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> totalExpense > 0
                                ? (entry.getValue() / totalExpense) * 100
                                : 0.0
                ));

        Map<String, Double> sortedExpense = expenseByCategory
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        return reportMapper.toResponse(
                month,
                totalIncome,
                totalExpense,
                netBalance,
                sortedExpense,
                expensePercentage,
                incomeByCategory
        );
    }
}
