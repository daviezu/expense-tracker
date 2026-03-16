package com.ylw.expensetracker.category;

import com.ylw.expensetracker.common.contract.Ownable;
import com.ylw.expensetracker.common.contract.SoftDeletable;
import com.ylw.expensetracker.common.entity.BaseEntity;
import com.ylw.expensetracker.user.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Objects;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@Builder
@AttributeOverride(name = "id", column = @Column(name = "category_id"))
public class Category extends BaseEntity
        implements SoftDeletable, Ownable {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private CategoryType type;

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Override
    public Long getUserId() {
        return Objects.nonNull(user) ? user.getId() : null;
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