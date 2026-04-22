package com.example.BankManagement.entity;

public class DepositRequest {

    public Long accountNo;
    public Double depositAmount;

    public DepositRequest(Long accountNo, Double depositAmount) {
        this.accountNo = accountNo;
        this.depositAmount = depositAmount;
    }

    public DepositRequest() {
    }

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public Double getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(Double depositAmount) {
        this.depositAmount = depositAmount;
    }

    @Override
    public String toString() {
        return "DepositRequest{" +
                "accountNo=" + accountNo +
                ", depositAmount=" + depositAmount +
                '}';
    }
}
