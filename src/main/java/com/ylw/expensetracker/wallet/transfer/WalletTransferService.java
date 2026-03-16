package com.ylw.expensetracker.wallet.transfer;

import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.user.User;
import com.ylw.expensetracker.user.UserService;
import com.ylw.expensetracker.wallet.Wallet;
import com.ylw.expensetracker.wallet.WalletService;
import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferRequest;
import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@Transactional
public class WalletTransferService extends BaseService<WalletTransfer> {

    private final WalletTransferRepository walletTransferRepository;
    private final UserService userService;
    private final WalletService walletService;
    private final WalletTransferMapper walletTransferMapper;

    public WalletTransferService(
            WalletTransferRepository walletTransferRepository,
            UserService userService,
            WalletService walletService,
            WalletTransferMapper walletTransferMapper) {
        super(walletTransferRepository, ErrorCode.TRANSFER_NOT_FOUND);
        this.walletTransferRepository = walletTransferRepository;
        this.userService = userService;
        this.walletService = walletService;
        this.walletTransferMapper = walletTransferMapper;
    }

    public List<WalletTransferResponse> findAllByUserId(Long userId) {
        log.info("Finding all transfers for user : {}", userId);
        return walletTransferRepository
                .findByUser_IdOrderByCreatedAtDesc(userId)
                .stream()
                .map(walletTransferMapper::toResponse)
                .toList();
    }

    public WalletTransferResponse transfer(
            Long userId, WalletTransferRequest request) {
        log.info("Processing transfer for user : {}", userId);

        if (request.getFromWalletId().equals(request.getToWalletId())) {
            throw new BusinessException(ErrorCode.SAME_WALLET_TRANSFER);
        }

        User user = userService.findById(userId);
        Wallet fromWallet = walletService.findById(request.getFromWalletId());
        Wallet toWallet = walletService.findById(request.getToWalletId());

        walletService.validateWalletOwnershipAndActive(
                fromWallet.getId(), userId
        );
        walletService.validateWalletOwnershipAndActive(
                toWallet.getId(), userId
        );

        walletService.deductBalance(fromWallet.getId(), request.getAmount());
        walletService.addBalance(toWallet.getId(), request.getAmount());

        WalletTransfer transfer = WalletTransfer.builder()
                .user(user)
                .fromWallet(fromWallet)
                .toWallet(toWallet)
                .amount(request.getAmount())
                .note(request.getNote())
                .build();

        return walletTransferMapper.toResponse(save(transfer));
    }
}