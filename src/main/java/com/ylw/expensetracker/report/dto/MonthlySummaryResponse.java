package com.ylw.expensetracker.report.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
@Builder
public class MonthlySummaryResponse {
    private String month;
    private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;
    private Map<String, Double> expenseByCategory;
    private Map<String, Double> expensePercentage;
    private Map<String, Double> incomeByCategory;
}