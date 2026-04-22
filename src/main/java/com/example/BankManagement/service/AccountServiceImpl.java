package com.example.BankManagement.service;

import com.example.BankManagement.entity.Account;
import com.example.BankManagement.entity.Customer;
import com.example.BankManagement.entity.DepositRequest;
import com.example.BankManagement.entity.WithdrawRequest;
import com.example.BankManagement.exception.BusinessRuleViolations;
import com.example.BankManagement.exception.ResourceNotFound;
import com.example.BankManagement.exception.ValidationErrors;
import com.example.BankManagement.repository.AccountDao;
import com.example.BankManagement.repository.CustomerDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
public class AccountServiceImpl implements AccountService{

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private CustomerDao customerDao;

    private static final double MIN_BALANCE = 1000;
    private static final double MAX_TRANSACTION_LIMIT = 100000;
    private static final String ACCOUNT_TYPE = "SAVINGS";

    @Override
    public Account createAccount(Integer customerId, Double initialDeposit) {

        Customer customer = customerDao.findById(customerId)
                .orElseThrow(() -> new ResourceNotFound("Customer not found"));


        if (initialDeposit < MIN_BALANCE) {
            throw new BusinessRuleViolations("Minimum balance must be : " +MIN_BALANCE );
        }

        Long accountNo = generateAccountNumber();

        Account account = new Account();
        account.setAccountNo(accountNo);
        account.setAccountType(ACCOUNT_TYPE);
        account.setBalance(initialDeposit);
        account.setCustomerId(customer);

        return accountDao.save(account);
    }

    @Override
    public Account viewAccount(Long accountNo) {
        return accountDao.findById(accountNo)
                .orElseThrow(() -> new ResourceNotFound("Account Not Found"));
    }

    private Long generateAccountNumber() {

        Long accountNo;

        do {
            String dateTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMddHHss"));

            int random = new Random().nextInt(100);
            String twoDigit = String.format("%02d", random);

            accountNo = Long.parseLong(dateTime + twoDigit);

        } while (accountDao.existsById(accountNo));

        return accountNo;
    }


    @Override
    public Account deposit(DepositRequest request){

        Account account = accountDao.findById(request.getAccountNo())
                .orElseThrow(() -> new ResourceNotFound("Account not found"));

        Double amount = request.getDepositAmount();

        if (amount==null)
            throw new ValidationErrors("Amount cannot be empty");

        if (account.getAccountNo()==null)
            throw new ValidationErrors("Account no. cannot be empty");

        if(amount <= 0){
            throw new ValidationErrors("Deposit amount must be greater than zero");
        }

        if(amount > MAX_TRANSACTION_LIMIT ){
            throw new BusinessRuleViolations("Maximum deposit per transaction is : " +MAX_TRANSACTION_LIMIT);
        }

        account.setBalance(account.getBalance() + amount);

        return accountDao.save(account);
    }

    @Override
    public Account withdraw(WithdrawRequest request) {

        Account account = accountDao.findById(request.getAccountNo())
                .orElseThrow(() -> new ResourceNotFound("Account not found"));

        Double amount = request.getWithdrawAmount();

        if (amount> account.getBalance())
            throw new BusinessRuleViolations("Insufficient balance");

        if (amount==null || amount <= 0) {
            throw new ValidationErrors("Withdrawal amount must be greater than zero");
        }

        if (amount > MAX_TRANSACTION_LIMIT) {
            throw new BusinessRuleViolations("Maximum withdrawal per transaction is : " +MAX_TRANSACTION_LIMIT);
        }

        double remainingBalance = account.getBalance() - amount;

        if (remainingBalance < MIN_BALANCE) {
            throw new BusinessRuleViolations("Minimum Balance Violation : " +MIN_BALANCE);
        }

        account.setBalance(remainingBalance);

        return accountDao.save(account);
    }
}