package com.example.BankManagement.service;

import com.example.BankManagement.entity.Account;
import com.example.BankManagement.entity.Customer;
import com.example.BankManagement.entity.DepositRequest;
import com.example.BankManagement.entity.WithdrawRequest;

public interface AccountService {

    Account createAccount(Integer customerId, Double initialDeposit);
    Account viewAccount(Long accountNo);
    Account deposit(DepositRequest request);
    Account withdraw(WithdrawRequest request);

}
