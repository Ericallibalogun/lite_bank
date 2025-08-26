package com.litebank.dtos;

import com.litebank.models.AccountType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateAccountResponse {
    private String accountNumber;
    private String accountHolderName;
    private AccountType accountType;
}
