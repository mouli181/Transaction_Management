package com.example.transaction.controller;

import com.example.transaction.entity.Account;
import com.example.transaction.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    // ✅ CREATE
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return service.createAccount(account);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return service.getAccountById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id,
                                 @RequestBody Account account) {
        return service.updateAccount(id, account);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {
        service.deleteAccount(id);
        return "Account deleted successfully";
    }

    // ✅ TRANSFER MONEY
    @PostMapping("/transfer")
    public String transferMoney(@RequestParam Long fromId,
                                @RequestParam Long toId,
                                @RequestParam double amount) {
        service.transferMoney(fromId, toId, amount);
        return "Transfer successful";
    }
}