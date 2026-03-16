package com.ylw.expensetracker.wallet.transfer.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletTransferRequest {

    @NotNull(message = "From wallet is required")
    private Long fromWalletId;

    @NotNull(message = "To wallet is required")
    private Long toWalletId;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    private String note;
}