package com.ylw.expensetracker.income;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.income.dto.IncomeRequest;
import com.ylw.expensetracker.income.dto.IncomeResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incomes")
@RequiredArgsConstructor
public class IncomeController {

    private final IncomeService incomeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<IncomeResponse>>> findAll(
            @CurrentUser Long userId,
            @RequestParam(required = false) String month) {
        return ResponseEntity.ok(
                ApiResponse.success(month != null
                        ? incomeService.findByUserIdAndMonth(userId, month)
                        : incomeService.findByUserId(userId))
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IncomeResponse>> findById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(incomeService.findIncomeById(id))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IncomeResponse>> create(
            @CurrentUser Long userId,
            @Valid @RequestBody IncomeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Income created successfully",
                        incomeService.createIncome(userId, request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<IncomeResponse>> update(
            @PathVariable Long id,
            @CurrentUser Long userId,
            @Valid @RequestBody IncomeRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Income updated successfully",
                        incomeService.updateIncome(id, userId, request))
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        incomeService.deleteIncome(id, userId);
        return ResponseEntity.ok(
                ApiResponse.success("Income deleted successfully", null)
        );
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<Map<String, Double>>> getMonthlySummary(
            @CurrentUser Long userId,
            @RequestParam String month) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        incomeService.getMonthlySummaryByCategory(userId, month))
        );
    }
}