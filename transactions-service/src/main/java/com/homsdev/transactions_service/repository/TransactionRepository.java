package com.homsdev.transactions_service.repository;

import com.homsdev.transactions_service.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByAccountIdAndOperationDateGreaterThanEqualAndOperationDateLessThan(
            String accountId, LocalDateTime start, LocalDateTime end);
}
