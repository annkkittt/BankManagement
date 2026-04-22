package com.example.BankManagement.entity;

import jakarta.persistence.*;
import org.hibernate.mapping.ToOne;

@Entity
@Table(name="Account")
public class Account {

    @Id
    public Long accountNo;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customerId")
    public Customer customerId;

    public Double balance;

    public String accountType;

    public Account(Long accountNo, Customer customerId, Double balance, String accountType) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.balance = balance;
        this.accountType = accountType;
    }

    public Account() {
    }

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public Customer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Customer customerId) {
        this.customerId = customerId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNo=" + accountNo +
                ", customerId=" + customerId +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
