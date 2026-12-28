package com.homsdev.transactions_service.service;

import com.homsdev.transactions_service.dto.CategorySummaryResponse;

import java.util.List;

public interface SummaryService {

    List<CategorySummaryResponse> getCategorySummary(String accountId, Integer month, Integer year);
}
