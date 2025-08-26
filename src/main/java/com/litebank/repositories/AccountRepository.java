package com.litebank.repositories;

import com.litebank.models.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,String> {

    Optional<Account> findByAccountNumber(String accountNumber);

    Optional<Account> findByUsername(String username);
}
