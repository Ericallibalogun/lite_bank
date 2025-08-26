package com.litebank.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class TransactionResponse {
    private String id;
    private String amount;
    private TransactionType transactionType;

}
