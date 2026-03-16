package com.ylw.expensetracker.wallet.transfer;

import com.ylw.expensetracker.common.repository.BaseRepository;
import java.util.List;

public interface WalletTransferRepository extends BaseRepository<WalletTransfer> {
    List<WalletTransfer> findByUser_IdOrderByCreatedAtDesc(Long userId);
}