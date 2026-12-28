package com.homsdev.transactions_service.service.impl;

import com.homsdev.transactions_service.dto.CategorySummaryResponse;
import com.homsdev.transactions_service.enums.TransactionType;
import com.homsdev.transactions_service.exception.ResourceNotFoundException;
import com.homsdev.transactions_service.model.Category;
import com.homsdev.transactions_service.model.Transaction;
import com.homsdev.transactions_service.repository.TransactionRepository;
import com.homsdev.transactions_service.service.SummaryService;
import com.homsdev.transactions_service.service.client.AccountClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SummaryServiceImpl implements SummaryService {

    private final TransactionRepository transactionRepository;
    private final AccountClient accountClient;

    @Override
    public List<CategorySummaryResponse> getCategorySummary(String accountId, Integer month, Integer year) {
        verifyAccountExists(accountId);

        List<Transaction> expenses = fetchTransactions(accountId, month, year).stream()
                .filter(transaction -> transaction.getType() == TransactionType.EXPENSE)
                .toList();

        Map<String, List<Transaction>> expensesByCategory = expenses.stream()
                .collect(Collectors.groupingBy(transaction -> transaction.getCategory().getId()));

        return expensesByCategory.values().stream()
                .map(this::toCategorySummary)
                .sorted(Comparator.comparing(CategorySummaryResponse::getTotal).reversed())
                .toList();
    }

    private List<Transaction> fetchTransactions(String accountId, Integer month, Integer year) {
        if (month == null && year != null) {
            LocalDateTime startOfYear = Year.of(year).atDay(1).atStartOfDay();
            return transactionRepository.findAllByAccountIdAndYearRange(
                    accountId, startOfYear, startOfYear.plusYears(1));
        }

        int selectedYear = year != null ? year : Year.now().getValue();
        YearMonth period = month == null ? YearMonth.now() : YearMonth.of(selectedYear, month);
        LocalDateTime start = period.atDay(1).atStartOfDay();
        LocalDateTime end = period.plusMonths(1).atDay(1).atStartOfDay();

        return transactionRepository
                .findByAccountIdAndOperationDateGreaterThanEqualAndOperationDateLessThan(accountId, start, end);
    }

    private void verifyAccountExists(String accountId) {
        if (accountId == null || accountId.isBlank()) {
            throw new ResourceNotFoundException("Account", accountId);
        }
        try {
            accountClient.getAccount(accountId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Account", accountId);
        }
    }

    private CategorySummaryResponse toCategorySummary(List<Transaction> categoryExpenses) {
        Category category = categoryExpenses.get(0).getCategory();
        BigDecimal total = categoryExpenses.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new CategorySummaryResponse(category.getId(), category.getName(), total, categoryExpenses.size());
    }
}
