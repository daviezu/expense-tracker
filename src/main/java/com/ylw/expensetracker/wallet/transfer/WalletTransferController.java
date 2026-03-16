package com.ylw.expensetracker.wallet.transfer;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferRequest;
import com.ylw.expensetracker.wallet.transfer.dto.WalletTransferResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class WalletTransferController {

    private final WalletTransferService walletTransferService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<WalletTransferResponse>>> findAll(
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        walletTransferService.findAllByUserId(userId))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<WalletTransferResponse>> transfer(
            @CurrentUser Long userId,
            @Valid @RequestBody WalletTransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Transfer completed successfully",
                        walletTransferService.transfer(userId, request))
        );
    }
}