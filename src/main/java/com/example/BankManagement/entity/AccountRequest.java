package com.example.BankManagement.entity;

public class AccountRequest {

    private Integer customerId;
    private Double deposit;


    public AccountRequest(Integer customerId, Double deposit) {
        this.customerId = customerId;
        this.deposit = deposit;
    }

    public AccountRequest() {
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Double getDeposit() {
        return deposit;
    }

    public void setDeposit(Double deposit) {
        this.deposit = deposit;
    }

    @Override
    public String toString() {
        return "AccountRequest{" +
                "customerId=" + customerId +
                ", deposit=" + deposit +
                '}';
    }
}
