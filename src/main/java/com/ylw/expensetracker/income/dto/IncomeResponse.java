package com.ylw.expensetracker.income.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Builder
public class IncomeResponse {
    private Long id;
    private Long walletId;
    private String walletName;
    private Long categoryId;
    private String categoryName;
    private BigDecimal amount;
    private String description;
    private Instant incomeDate;
    private Instant createdAt;
}