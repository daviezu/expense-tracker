package com.ylw.expensetracker.common.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // Authentication
    USER_ALREADY_EXISTS(
            "USER_ALREADY_EXISTS",
            "User with email : %s already exists"
    ),
    INVALID_CREDENTIALS("INVALID_CREDENTIALS", "Invalid email or password"),

    // Authorization
    UNAUTHORIZED_ACCESS("UNAUTHORIZED_ACCESS", "You are not authorized to access this resource"),

    // Wallet
    WALLET_NOT_FOUND("WALLET_NOT_FOUND", "Wallet not found with id : %s"),
    WALLET_INACTIVE("WALLET_INACTIVE", "Wallet is inactive with id : %s"),
    INSUFFICIENT_BALANCE("INSUFFICIENT_BALANCE", "Insufficient balance on wallet : %s"),
    SAME_WALLET_TRANSFER("SAME_WALLET_TRANSFER", "Cannot transfer to the same wallet"),

    // Category
    CATEGORY_NOT_FOUND("CATEGORY_NOT_FOUND", "Category not found with id : %s"),
    CATEGORY_ALREADY_EXISTS("CATEGORY_ALREADY_EXISTS", "Category with name : %s already exists"), // ← tambah ini
    DEFAULT_CATEGORY_DELETE("DEFAULT_CATEGORY_DELETE", "Default category cannot be deleted"),
    CATEGORY_TYPE_MISMATCH("CATEGORY_TYPE_MISMATCH", "Category type does not match transaction type"),

    // Expense
    EXPENSE_NOT_FOUND("EXPENSE_NOT_FOUND", "Expense not found with id : %s"),

    // Income
    INCOME_NOT_FOUND("INCOME_NOT_FOUND", "Income not found with id : %s"),

    // Transfer
    TRANSFER_NOT_FOUND("TRANSFER_NOT_FOUND", "Transfer not found with id : %s"),

    // User
    USER_NOT_FOUND("USER_NOT_FOUND", "User not found with id : %s"),

    // General
    DELETION_NOT_SUPPORTED("DELETION_NOT_SUPPORTED", "This entity does not support deletion"),
    ACTIVATION_NOT_SUPPORTED("ACTIVATION_NOT_SUPPORTED", "This entity does not support activation"),
    VALIDATION_ERROR("VALIDATION_ERROR", "Validation error : %s"),
    INTERNAL_SERVER_ERROR("INTERNAL_SERVER_ERROR", "Internal server error"),
    SUCCESS("SUCCESS", "Success");

    private final String code;
    private final String messageTemplate;

    ErrorCode(String code, String messageTemplate) {
        this.code = code;
        this.messageTemplate = messageTemplate;
    }

    public String getMessage(Object... args) {
        return args.length > 0
                ? String.format(messageTemplate, args)
                : messageTemplate;
    }
}