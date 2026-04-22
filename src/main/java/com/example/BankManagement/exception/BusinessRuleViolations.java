package com.example.BankManagement.exception;

public class BusinessRuleViolations extends RuntimeException {
    public BusinessRuleViolations(String message) {
        super(message);
    }
}
