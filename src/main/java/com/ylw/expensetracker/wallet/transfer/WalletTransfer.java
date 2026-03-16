package com.ylw.expensetracker.wallet.transfer;

import com.ylw.expensetracker.common.contract.Ownable;
import com.ylw.expensetracker.common.entity.BaseEntity;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.wallet.Wallet;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "wallet_transfers")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@AttributeOverride(name = "id", column = @Column(name = "transfer_id"))
public class WalletTransfer extends BaseEntity
        implements Ownable {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_wallet_id", nullable = false)
    private Wallet fromWallet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_wallet_id", nullable = false)
    private Wallet toWallet;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column()
    private String note;

    @Override
    public Long getUserId() {
        return user.getId();
    }
}