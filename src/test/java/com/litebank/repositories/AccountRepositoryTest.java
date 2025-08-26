package com.litebank.repositories;

import com.litebank.models.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class AccountRepositoryTest {
    @Autowired
    AccountRepository accountRepository;

@Test
    @Sql(scripts = {"/db/data.sql"})
    void findByAccountNumber(){
    Optional<Account> account= accountRepository.findByAccountNumber("0123456789");
    Account customerAccount = account.orElseThrow(RuntimeException::new);
    assertNotNull(customerAccount);
}
}