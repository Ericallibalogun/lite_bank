package com.litebank.dtos;

import com.litebank.models.TransactionStatus;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Transaction;

import java.math.BigDecimal;
@Getter
@Setter
public class DepositResponse {
    private Transaction transaction;
    private String transactionId;
    private BigDecimal amount;
    private TransactionStatus transactionStatus;

}
