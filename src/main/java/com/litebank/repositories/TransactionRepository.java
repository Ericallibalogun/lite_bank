package com.litebank.repositories;

import com.litebank.models.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface TransactionRepository extends JpaRepository<Transaction, String> {
    @Query("select t from Transaction t where t.accountNumber =:accountNumber")
    Page<Transaction> retrieveTransactionByAccountNumber(String accountNumber, Pageable pageable);
}
