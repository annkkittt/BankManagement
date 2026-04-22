package com.example.BankManagement.controller;

import com.example.BankManagement.entity.*;
import com.example.BankManagement.service.AccountServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountServiceImpl accountService;

    @PostMapping("/create")
    public Long createAccount(@RequestBody AccountRequest request) {

        Account account=accountService.createAccount(
                request.getCustomerId(),
                request.getDeposit()
        );

        return account.getAccountNo();
    }
    @GetMapping("/{accountNo}")
    public Account viewAccount(@PathVariable Long accountNo) {
        return accountService.viewAccount(accountNo);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Account> deposit(@RequestBody DepositRequest request){

        Account updatedAccount = accountService.deposit(request);

        return ResponseEntity.ok(updatedAccount);
    }

    @PostMapping("/withdraw")
    public Account withdraw(@RequestBody WithdrawRequest request) {
        return accountService.withdraw(request);
    }
}