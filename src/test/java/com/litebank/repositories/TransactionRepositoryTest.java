package com.litebank.repositories;

import com.litebank.models.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class TransactionRepositoryTest {
    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    @Sql(scripts = {"/db/data.sql"})
    void retrieveAccountNumber(){
        String accountNumber= "1234567890";
        Pageable pageable = PageRequest.of(0, 5);
        Page<Transaction> transactions = transactionRepository.retrieveTransactionByAccountNumber(accountNumber,pageable);
        assertThat(transactions).isNotNull();
        assertThat(transactions.getContent().size()).isEqualTo(5);
    }
}