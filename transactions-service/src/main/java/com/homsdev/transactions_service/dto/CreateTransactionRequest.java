package com.homsdev.transactions_service.dto;

import com.homsdev.transactions_service.enums.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data needed to create a new transaction")
public class CreateTransactionRequest {
    @Schema(description = "Kind of transaction: INCOME, EXPENSE or TRANSFER", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "type is required")
    private TransactionType type;
    @Schema(description = "Free text describing the transaction", example = "Weekly groceries")
    private String description;
    @Schema(description = "Positive amount of the transaction", example = "25.50", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "amount is required")
    private BigDecimal amount;
    @Schema(description = "ISO 4217 currency code", example = "USD")
    private String currency;
    @Schema(description = "Date and time when the operation happened", example = "2026-11-19T23:35:00", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "operationDate is required")
    private LocalDateTime operationDate;
    @Schema(description = "Id of the account that owns this transaction", example = "acc-1001", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "accountId is required")
    private String accountId;
    @Schema(description = "Id of an existing, active category", example = "c0a80121-7b5e-4c3a-9d1f-2a4b6c8d9e0f", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "categoryId is required")
    private String categoryId;
}
