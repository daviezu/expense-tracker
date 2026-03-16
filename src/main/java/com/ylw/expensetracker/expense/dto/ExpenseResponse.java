package com.ylw.expensetracker.expense.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Builder
public class ExpenseResponse {
    private Long id;
    private Long walletId;
    private String walletName;
    private Long categoryId;
    private String categoryName;
    private BigDecimal amount;
    private String description;
    private Instant expenseDate;
    private Instant createdAt;
}