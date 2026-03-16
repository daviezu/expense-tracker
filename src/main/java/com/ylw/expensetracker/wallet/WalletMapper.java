package com.ylw.expensetracker.wallet;

import com.ylw.expensetracker.wallet.dto.WalletRequest;
import com.ylw.expensetracker.wallet.dto.WalletResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WalletMapper {
    Wallet toEntity(WalletRequest request);
    WalletResponse toResponse(Wallet wallet);
}