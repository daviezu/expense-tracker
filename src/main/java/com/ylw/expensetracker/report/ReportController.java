package com.ylw.expensetracker.report;

import com.ylw.expensetracker.common.annotation.CurrentUser;
import com.ylw.expensetracker.common.response.ApiResponse;
import com.ylw.expensetracker.report.dto.MonthlySummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/monthly-summary")
    public ResponseEntity<ApiResponse<MonthlySummaryResponse>> getMonthlySummary(
            @CurrentUser Long userId,
            @RequestParam String month) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        reportService.getMonthlySummary(userId, month))
        );
    }
}
