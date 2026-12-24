package com.homsdev.transactions_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Total expenses of one category for an account and period")
public class CategorySummaryResponse {
    @Schema(description = "Category id (UUID)", example = "c0a80121-7b5e-4c3a-9d1f-2a4b6c8d9e0f")
    private String categoryId;
    @Schema(description = "Category name", example = "Videogames")
    private String categoryName;
    @Schema(description = "Sum of the expense amounts", example = "56725.00")
    private BigDecimal total;
    @Schema(description = "Number of expense transactions", example = "10")
    private long items;
}
