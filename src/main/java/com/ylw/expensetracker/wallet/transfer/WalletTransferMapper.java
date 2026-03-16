package com.ylw.expensetracker.wallet.transfer;

import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferRequest;
import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WalletTransferMapper {
    @Mapping(source = "fromWalletId", target = "fromWallet.id")
    @Mapping(source = "toWalletId", target = "toWallet.id")
    WalletTransfer toEntity(WalletTransferRequest request);

    @Mapping(source = "fromWallet.id", target = "fromWalletId")
    @Mapping(source = "fromWallet.name", target = "fromWalletName")
    @Mapping(source = "toWallet.id", target = "toWalletId")
    @Mapping(source = "toWallet.name", target = "toWalletName")
    @Mapping(source = "createdAt", target = "transferredAt")
    WalletTransferResponse toResponse(WalletTransfer transfer);
}