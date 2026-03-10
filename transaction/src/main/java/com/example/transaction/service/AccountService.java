package com.example.transaction.service;

import com.example.transaction.entity.Account;
import com.example.transaction.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    @Autowired
    private AccountRepository repository;

    // ✅ CREATE
    public Account createAccount(Account account) {
        return repository.save(account);
    }

    // ✅ READ ALL
    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    // ✅ READ BY ID
    public Account getAccountById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // ✅ UPDATE
    public Account updateAccount(Long id, Account updatedAccount) {
        Account account = getAccountById(id);
        account.setName(updatedAccount.getName());
        account.setBalance(updatedAccount.getBalance());
        return repository.save(account);
    }

    // ✅ DELETE
    public void deleteAccount(Long id) {
        repository.deleteById(id);
    }

    // ✅ TRANSFER MONEY (Transactional Example)
    @Transactional
    public void transferMoney(Long fromId, Long toId, double amount) {

        Account from = getAccountById(fromId);
        Account to = getAccountById(toId);

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Debit
        from.setBalance(from.getBalance() - amount);
        repository.save(from);

         // Uncomment to test rollback
//         if (true) throw new RuntimeException("Transfer failed!");

        // Credit
        to.setBalance(to.getBalance() + amount);
        repository.save(to);
    }
}
