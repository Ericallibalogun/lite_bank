package com.litebank.services;

import com.litebank.dtos.CreateTransactionRequest;
import com.litebank.dtos.CreateTransactionResponse;
import com.litebank.dtos.TransactionResponse;
import com.litebank.models.Transaction;

import java.util.List;

public interface TransactionService {
    CreateTransactionResponse create(CreateTransactionRequest transactionRequest);
    TransactionResponse getTransactionBy(String id);

    List<TransactionResponse> getTransactionsFor(String accountNumber);
}
