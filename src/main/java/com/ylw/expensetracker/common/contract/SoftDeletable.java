package com.ylw.expensetracker.common.contract;

public interface SoftDeletable {
    Boolean getIsDeleted();
    void setIsDeleted(Boolean isDeleted);
}