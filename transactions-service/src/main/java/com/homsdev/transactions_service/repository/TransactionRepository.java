package com.homsdev.transactions_service.repository;

import com.homsdev.transactions_service.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByAccountIdAndOperationDateGreaterThanEqualAndOperationDateLessThan(
            String accountId, LocalDateTime start, LocalDateTime end);

    @Query("select t from Transaction t where t.accountId = :accountId "
            + "and t.operationDate >= :start and t.operationDate < :end")
    List<Transaction> findAllByAccountIdAndYearRange(@Param("accountId") String accountId,
                                                     @Param("start") LocalDateTime start,
                                                     @Param("end") LocalDateTime end);
}
