package com.ylw.expensetracker.report;

import com.ylw.expensetracker.report.dto.MonthlySummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.Map;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReportMapper {

    default MonthlySummaryResponse toResponse(
            String month,
            Double totalIncome,
            Double totalExpense,
            Double netBalance,
            Map<String, Double> expenseByCategory,
            Map<String, Double> expensePercentage,
            Map<String, Double> incomeByCategory) {

        return MonthlySummaryResponse.builder()
                .month(month)
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .netBalance(netBalance)
                .expenseByCategory(expenseByCategory)
                .expensePercentage(expensePercentage)
                .incomeByCategory(incomeByCategory)
                .build();
    }
}