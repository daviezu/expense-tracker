package com.ylw.expensetracker.expense;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.expense.dto.ExpenseRequest;
import com.ylw.expensetracker.expense.dto.ExpenseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> findAll(
            @CurrentUser Long userId,
            @RequestParam(required = false) String month) {
        return ResponseEntity.ok(
                ApiResponse.success(month != null
                        ? expenseService.findByUserIdAndMonth(userId, month)
                        : expenseService.findByUserId(userId))
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> findById(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseService.findExpenseById(id))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseResponse>> create(
            @CurrentUser Long userId,
            @Valid @RequestBody ExpenseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Expense created successfully",
                        expenseService.createExpense(userId, request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> update(
            @PathVariable Long id,
            @CurrentUser Long userId,
            @Valid @RequestBody ExpenseRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Expense updated successfully",
                        expenseService.updateExpense(id, userId, request))
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id,
            @CurrentUser Long userId) {
        expenseService.deleteExpense(id, userId);
        return ResponseEntity.ok(
                ApiResponse.success("Expense deleted successfully", null)
        );
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<Map<String, Double>>> getMonthlySummary(
            @CurrentUser Long userId,
            @RequestParam String month) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        expenseService.getMonthlySummaryByCategory(userId, month))
        );
    }
}