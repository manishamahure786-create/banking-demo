
package org.example.BankingManagementSystem.service;

import org.example.BankingManagementSystem.entity.Account;
import org.example.BankingManagementSystem.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Optional<Account> getAccountByNumber(int accountNumber) {
        return accountRepository.findById(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

}
