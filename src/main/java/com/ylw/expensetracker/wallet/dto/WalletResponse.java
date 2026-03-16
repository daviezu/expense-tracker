package com.ylw.expensetracker.wallet.dto;

import com.ylw.expensetracker.wallet.WalletType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Builder
public class WalletResponse {
    private Long id;
    private String name;
    private WalletType type;
    private BigDecimal balance;
    private String currency;
    private Boolean isActive;
    private Instant createdAt;
}