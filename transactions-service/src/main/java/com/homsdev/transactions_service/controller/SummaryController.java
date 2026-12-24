package com.homsdev.transactions_service.controller;

import com.homsdev.transactions_service.dto.CategorySummaryResponse;
import com.homsdev.transactions_service.service.SummaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transaction/summaries")
@RequiredArgsConstructor
@Tag(name = "Summaries", description = "Expense summaries grouped by category")
public class SummaryController {

    private final SummaryService summaryService;

    @GetMapping("/category")
    @Operation(summary = "Summarize expenses by category",
            description = "Returns the expenses of one account grouped by category. Without month and year, "
                    + "uses the current month. Only month uses the current year. Only year uses the whole year. "
                    + "Returns 404 when account is missing or unknown and 204 when there are no expenses.")
    @ApiResponse(responseCode = "200", description = "Expense totals per category")
    @ApiResponse(responseCode = "204", description = "No expenses found for the period")
    @ApiResponse(responseCode = "404", description = "Account is missing or does not exist")
    public ResponseEntity<List<CategorySummaryResponse>> getCategorySummary(
            @Parameter(description = "Account id", example = "acc-1")
            @RequestParam(required = false) String account,
            @Parameter(description = "Month number (1-12)", example = "2")
            @RequestParam(required = false) @Min(1) @Max(12) Integer month,
            @Parameter(description = "Four-digit year", example = "2026")
            @RequestParam(required = false) @Min(1) Integer year) {
        List<CategorySummaryResponse> summary = summaryService.getCategorySummary(account, month, year);
        if (summary.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(summary);
    }
}
