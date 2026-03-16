package com.ylw.expensetracker.wallet;

import com.ylw.expensetracker.common.repository.BaseRepository;
import java.util.List;
import java.util.Optional;

public interface WalletRepository extends BaseRepository<Wallet> {

    List<Wallet> findByUser_IdAndIsDeletedFalseOrderByNameAsc(Long userId);
    Optional<Wallet> findByIdAndUser_IdAndIsDeletedFalse(Long id, Long userId);
}