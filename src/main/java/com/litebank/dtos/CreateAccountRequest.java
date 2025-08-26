package com.litebank.dtos;

import com.litebank.models.AccountType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateAccountRequest {
    private String name;
    private String username;
    private String password;
    private AccountType accountType;
}
