package com.ylw.expensetracker.wallet;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.wallet.dto.WalletRequest;
import com.ylw.expensetracker.wallet.dto.WalletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<WalletResponse>>> findAll(
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        walletService.findAllByUserId(userId))
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WalletResponse>> findById(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        walletService.findWalletByIdAndUserId(id, userId))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<WalletResponse>> create(
            @CurrentUser Long userId,
            @Valid @RequestBody WalletRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Wallet created successfully",
                        walletService.createWallet(userId, request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WalletResponse>> update(
            @PathVariable Long id,
            @CurrentUser Long userId,
            @Valid @RequestBody WalletRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Wallet updated successfully",
                        walletService.updateWallet(id, userId, request))
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        walletService.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Wallet deleted successfully", null)
        );
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activate(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        walletService.activate(id);
        return ResponseEntity.ok(
                ApiResponse.success("Wallet activated successfully", null)
        );
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        walletService.deactivate(id);
        return ResponseEntity.ok(
                ApiResponse.success("Wallet deactivated successfully", null)
        );
    }
}