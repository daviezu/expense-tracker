package com.ylw.expensetracker.wallet;

import com.ylw.expensetracker.common.contract.Activatable;
import com.ylw.expensetracker.common.contract.Ownable;
import com.ylw.expensetracker.common.contract.SoftDeletable;
import com.ylw.expensetracker.common.entity.BaseEntity;
import com.ylw.expensetracker.user.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "wallets")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@Builder
@AttributeOverride(name = "id", column = @Column(name = "wallet_id"))
public class Wallet extends BaseEntity
        implements SoftDeletable, Ownable, Activatable {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private WalletType type;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false, length = 10)
    private String currency;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted;

    @Override
    public Long getUserId() {
        return user.getId();
    }

    @Override
    public Boolean getIsActive() {
        return isActive;
    }

    @Override
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public Boolean getIsDeleted() {
        return isDeleted;
    }

    @Override
    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }
}