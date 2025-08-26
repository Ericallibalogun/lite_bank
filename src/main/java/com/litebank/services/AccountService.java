package com.litebank.services;

import com.litebank.dtos.*;

public interface AccountService {
    DepositResponse deposit(DepositRequest depositRequest);
    ViewAccountResponse viewDetailsFor(String accountNumber);
    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);
}
