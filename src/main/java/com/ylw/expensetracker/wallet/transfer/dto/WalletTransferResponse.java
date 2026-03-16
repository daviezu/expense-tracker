package com.ylw.expensetracker.wallet.transfer.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Builder
public class WalletTransferResponse {
    private Long id;
    private Long fromWalletId;
    private String fromWalletName;
    private Long toWalletId;
    private String toWalletName;
    private BigDecimal amount;
    private String note;
    private Instant transferredAt;
}