package com.example.BankManagement.entity;

public class WithdrawRequest {

    private Long accountNo;
    private Double withdrawAmount;

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public Double getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Double withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public WithdrawRequest(Long accountNo, Double withdrawAmount) {
        this.accountNo = accountNo;
        this.withdrawAmount = withdrawAmount;
    }

    public WithdrawRequest() {
    }

    @Override
    public String toString() {
        return "WithdrawRequest{" +
                "accountNo=" + accountNo +
                ", withdrawAmount=" + withdrawAmount +
                '}';
    }
}
