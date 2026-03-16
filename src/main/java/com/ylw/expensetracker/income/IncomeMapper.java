package com.ylw.expensetracker.income;

import com.ylw.expensetracker.income.dto.IncomeRequest;
import com.ylw.expensetracker.income.dto.IncomeResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface IncomeMapper {
    @Mapping(source = "walletId", target = "wallet.id")
    @Mapping(source = "categoryId", target = "category.id")
    Income toEntity(IncomeRequest request);

    @Mapping(source = "wallet.id", target = "walletId")
    @Mapping(source = "wallet.name", target = "walletName")
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    IncomeResponse toResponse(Income income);
}