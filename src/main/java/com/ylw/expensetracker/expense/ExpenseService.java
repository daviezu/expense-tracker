package com.ylw.expensetracker.expense;

import com.ylw.expensetracker.category.Category;
import com.ylw.expensetracker.category.CategoryService;
import com.ylw.expensetracker.category.CategoryType;
import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.expense.dto.ExpenseRequest;
import com.ylw.expensetracker.expense.dto.ExpenseResponse;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.user.UserService;
import com.ylw.expensetracker.wallet.Wallet;
import com.ylw.expensetracker.wallet.WalletService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class ExpenseService extends BaseService<Expense> {

    private final ExpenseRepository expenseRepository;
    private final UserService userService;
    private final WalletService walletService;
    private final CategoryService categoryService;
    private final ExpenseMapper expenseMapper;

    public ExpenseService(
            ExpenseRepository expenseRepository,
            UserService userService,
            WalletService walletService,
            CategoryService categoryService,
            ExpenseMapper expenseMapper) {
        super(expenseRepository, ErrorCode.EXPENSE_NOT_FOUND);
        this.expenseRepository = expenseRepository;
        this.userService = userService;
        this.walletService = walletService;
        this.categoryService = categoryService;
        this.expenseMapper = expenseMapper;
    }

    public List<ExpenseResponse> findByUserId(Long userId) {
        log.info("Finding all expenses for user : {}", userId);
        return expenseRepository
                .findByUserIdAndIsDeletedFalseOrderByExpenseDateDesc(userId)
                .stream()
                .map(expenseMapper::toResponse)
                .toList();
    }

    public List<ExpenseResponse> findByUserIdAndMonth(
            Long userId, String month) {
        log.info("Finding expenses for user : {}, month : {}", userId, month);
        return expenseRepository
                .findByUserIdAndMonth(userId, month)
                .stream()
                .map(expenseMapper::toResponse)
                .toList();
    }

    public ExpenseResponse findExpenseById(Long id) {
        log.info("Finding expense with id : {}", id);
        return expenseMapper.toResponse(findById(id));
    }

    public ExpenseResponse createExpense(Long userId, ExpenseRequest request) {
        log.info("Creating expense for user : {}", userId);
        User user = userService.findById(userId);
        Wallet wallet = walletService.findById(request.getWalletId());
        Category category = categoryService.findById(request.getCategoryId());

        if (!category.getType().equals(CategoryType.EXPENSE)) {
            throw new BusinessException(ErrorCode.CATEGORY_TYPE_MISMATCH);
        }

        walletService.validateWalletOwnershipAndActive(wallet.getId(), userId);
        walletService.deductBalance(wallet.getId(), request.getAmount());

        Expense expense = expenseMapper.toEntity(request);
        expense.setUser(user);
        expense.setWallet(wallet);
        expense.setCategory(category);
        expense.setIsDeleted(false);

        return expenseMapper.toResponse(save(expense));
    }

    public ExpenseResponse updateExpense(
            Long id, Long userId, ExpenseRequest request) {
        log.info("Updating expense id : {} for user : {}", id, userId);
        Expense existing = findById(id);
        validateOwnership(existing, userId);

        if (existing.getAmount().compareTo(request.getAmount()) != 0) {
            log.info("Amount changed — adjusting wallet balance");
            walletService.addBalance(
                    existing.getWallet().getId(), existing.getAmount()
            );
            walletService.deductBalance(
                    existing.getWallet().getId(), request.getAmount()
            );
        }

        existing.setAmount(request.getAmount());
        existing.setDescription(request.getDescription());
        existing.setExpenseDate(request.getExpenseDate());
        return expenseMapper.toResponse(save(existing));
    }

    public Map<String, Double> getMonthlySummaryByCategory(
            Long userId, String month) {
        log.info("Getting monthly summary for user : {}, month : {}",
                userId, month);
        return expenseRepository
                .findMonthlySummaryByUserId(userId, month)
                .stream()
                .collect(Collectors.toMap(
                        row -> (String) row[1],
                        row -> ((Number) row[2]).doubleValue()
                ));
    }

    public Double getTotalByMonth(Long userId, String month) {
        return expenseRepository.findTotalByUserIdAndMonth(userId, month);
    }

    public void deleteExpense(Long id, Long userId) {
        log.info("Soft deleting expense id : {} for user : {}", id, userId);
        Expense existing = findById(id);
        validateOwnership(existing, userId);

        // balance dikembalikan karena expense dihapus
        walletService.addBalance(
                existing.getWallet().getId(),
                existing.getAmount()
        );

        existing.setIsDeleted(true);
        save(existing);
    }

}