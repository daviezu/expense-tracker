package com.ylw.expensetracker.expense;

import com.ylw.expensetracker.expense.dto.ExpenseRequest;
import com.ylw.expensetracker.expense.dto.ExpenseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ExpenseMapper {
    @Mapping(source = "walletId", target = "wallet.id")
    @Mapping(source = "categoryId", target = "category.id")
    Expense toEntity(ExpenseRequest request);

    @Mapping(source = "wallet.id", target = "walletId")
    @Mapping(source = "wallet.name", target = "walletName")
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ExpenseResponse toResponse(Expense expense);
}