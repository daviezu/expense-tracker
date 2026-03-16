package com.ylw.expensetracker.wallet;

import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.user.UserService;
import com.ylw.expensetracker.wallet.dto.WalletRequest;
import com.ylw.expensetracker.wallet.dto.WalletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
@Transactional
public class WalletService extends BaseService<Wallet> {

    private final WalletRepository walletRepository;
    private final UserService userService;
    private final WalletMapper walletMapper;

    public WalletService(
            WalletRepository walletRepository,
            UserService userService,
            WalletMapper walletMapper) {
        super(walletRepository, ErrorCode.WALLET_NOT_FOUND);
        this.walletRepository = walletRepository;
        this.userService = userService;
        this.walletMapper = walletMapper;
    }

    public List<WalletResponse> findAllByUserId(Long userId) {
        log.info("Finding all wallets for user : {}", userId);
        return walletRepository
                .findByUser_IdAndIsDeletedFalseOrderByNameAsc(userId)
                .stream()
                .map(walletMapper::toResponse)
                .toList();
    }

    public WalletResponse findWalletByIdAndUserId(Long id, Long userId) {
        log.info("Finding wallet id : {} for user : {}", id, userId);
        Wallet wallet = walletRepository
                .findByIdAndUser_IdAndIsDeletedFalse(id, userId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.WALLET_NOT_FOUND
                ));
        return walletMapper.toResponse(wallet);
    }

    public WalletResponse createWallet(Long userId, WalletRequest request) {
        log.info("Creating wallet for user : {}", userId);
        User user = userService.findById(userId);
        Wallet wallet = walletMapper.toEntity(request);
        wallet.setUser(user);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setCurrency("IDR");
        wallet.setIsActive(true);
        wallet.setIsDeleted(false);
        return walletMapper.toResponse(save(wallet));
    }

    public WalletResponse updateWallet(Long id, Long userId, WalletRequest request) {
        log.info("Updating wallet id : {} for user : {}", id, userId);
        Wallet existing = walletRepository
                .findByIdAndUser_IdAndIsDeletedFalse(id, userId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.WALLET_NOT_FOUND
                ));
        existing.setName(request.getName());
        existing.setType(request.getType());
        return walletMapper.toResponse(save(existing));
    }

    public void validateWalletOwnershipAndActive(Long walletId, Long userId) {
        log.info("Validating wallet id : {} for user : {}", walletId, userId);
        Wallet wallet = walletRepository
                .findByIdAndUser_IdAndIsDeletedFalse(walletId, userId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.WALLET_NOT_FOUND
                ));
        if (!wallet.getIsActive()) {
            throw new BusinessException(ErrorCode.WALLET_INACTIVE, walletId);
        }
    }

    public void deductBalance(Long walletId, BigDecimal amount) {
        log.info("Deducting balance wallet id : {}, amount : {}",
                walletId, amount);
        Wallet wallet = findById(walletId);
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new BusinessException(
                    ErrorCode.INSUFFICIENT_BALANCE, wallet.getName()
            );
        }
        wallet.setBalance(wallet.getBalance().subtract(amount));
        save(wallet);
    }

    public void addBalance(Long walletId, BigDecimal amount) {
        log.info("Adding balance wallet id : {}, amount : {}",
                walletId, amount);
        Wallet wallet = findById(walletId);
        wallet.setBalance(wallet.getBalance().add(amount));
        save(wallet);
    }
}