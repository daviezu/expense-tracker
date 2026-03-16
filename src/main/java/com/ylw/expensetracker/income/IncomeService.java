package com.ylw.expensetracker.income;

import com.ylw.expensetracker.category.Category;
import com.ylw.expensetracker.category.CategoryService;
import com.ylw.expensetracker.category.CategoryType;
import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.income.dto.IncomeRequest;
import com.ylw.expensetracker.income.dto.IncomeResponse;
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
public class IncomeService extends BaseService<Income> {

    private final IncomeRepository incomeRepository;
    private final UserService userService;
    private final WalletService walletService;
    private final CategoryService categoryService;
    private final IncomeMapper incomeMapper;

    public IncomeService(
            IncomeRepository incomeRepository,
            UserService userService,
            WalletService walletService,
            CategoryService categoryService,
            IncomeMapper incomeMapper) {
        super(incomeRepository, ErrorCode.INCOME_NOT_FOUND);
        this.incomeRepository = incomeRepository;
        this.userService = userService;
        this.walletService = walletService;
        this.categoryService = categoryService;
        this.incomeMapper = incomeMapper;
    }

    public List<IncomeResponse> findByUserId(Long userId) {
        log.info("Finding all incomes for user : {}", userId);
        return incomeRepository
                .findByUser_IdAndIsDeletedFalseOrderByIncomeDateDesc(userId)
                .stream()
                .map(incomeMapper::toResponse)
                .toList();
    }

    public List<IncomeResponse> findByUserIdAndMonth(
            Long userId, String month) {
        log.info("Finding incomes for user : {}, month : {}", userId, month);
        return incomeRepository
                .findByUserIdAndMonth(userId, month)
                .stream()
                .map(incomeMapper::toResponse)
                .toList();
    }

    public IncomeResponse findIncomeById(Long id) {
        log.info("Finding income with id : {}", id);
        return incomeMapper.toResponse(findById(id));
    }

    public IncomeResponse createIncome(Long userId, IncomeRequest request) {
        log.info("Creating income for user : {}", userId);
        User user = userService.findById(userId);
        Wallet wallet = walletService.findById(request.getWalletId());
        Category category = categoryService.findById(request.getCategoryId());

        if (!category.getType().equals(CategoryType.INCOME)) {
            throw new BusinessException(ErrorCode.CATEGORY_TYPE_MISMATCH);
        }

        walletService.validateWalletOwnershipAndActive(wallet.getId(), userId);
        walletService.addBalance(wallet.getId(), request.getAmount());

        Income income = incomeMapper.toEntity(request);
        income.setUser(user);
        income.setWallet(wallet);
        income.setCategory(category);
        income.setIsDeleted(false);

        return incomeMapper.toResponse(save(income));
    }

    public IncomeResponse updateIncome(
            Long id, Long userId, IncomeRequest request) {
        log.info("Updating income id : {} for user : {}", id, userId);
        Income existing = findById(id);
        validateOwnership(existing, userId);

        if (existing.getAmount().compareTo(request.getAmount()) != 0) {
            log.info("Amount changed — adjusting wallet balance");
            walletService.deductBalance(
                    existing.getWallet().getId(), existing.getAmount()
            );
            walletService.addBalance(
                    existing.getWallet().getId(), request.getAmount()
            );
        }

        existing.setAmount(request.getAmount());
        existing.setDescription(request.getDescription());
        existing.setIncomeDate(request.getIncomeDate());
        return incomeMapper.toResponse(save(existing));
    }

    public Map<String, Double> getMonthlySummaryByCategory(
            Long userId, String month) {
        log.info("Getting monthly summary for user : {}, month : {}",
                userId, month);
        return incomeRepository
                .findMonthlySummaryByUserId(userId, month)
                .stream()
                .collect(Collectors.toMap(
                        row -> (String) row[1],
                        row -> ((Number) row[2]).doubleValue()
                ));
    }

    public Double getTotalByMonth(Long userId, String month) {
        return incomeRepository.findTotalByUserIdAndMonth(userId, month);
    }

    public void deleteIncome(Long id, Long userId) {
        log.info("Soft deleting income id : {} for user : {}", id, userId);
        Income existing = findById(id);
        validateOwnership(existing, userId);

        // balance dikurangi karena income dihapus
        walletService.deductBalance(
                existing.getWallet().getId(),
                existing.getAmount()
        );

        existing.setIsDeleted(true);
        save(existing);
    }
}