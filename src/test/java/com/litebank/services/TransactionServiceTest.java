package com.litebank.services;

import com.litebank.dtos.CreateTransactionRequest;
import com.litebank.dtos.CreateTransactionResponse;
import com.litebank.dtos.TransactionResponse;
import com.litebank.dtos.TransactionType;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Slf4j
class TransactionServiceTest {
    @Autowired
    private TransactionService transactionService;

    @Test
    void testCanCreateTransaction(){
        CreateTransactionRequest transactionRequest = new CreateTransactionRequest();
        transactionRequest.setTransactionType(TransactionType.CREDIT);
        transactionRequest.setAccountNumber("0123456789");
        transactionRequest.setAmount(new BigDecimal("20000.00"));

        CreateTransactionResponse response = transactionService.create(transactionRequest);
        assertNotNull(response);
        TransactionResponse transaction = transactionService.getTransactionBy(response.getId());

        log.info("transaction response-----> {}", transaction);
        assertThat(transaction).isNotNull();
        assertThat(transaction.getAmount())
                .isEqualTo(transactionRequest.getAmount().toString());

    }
}