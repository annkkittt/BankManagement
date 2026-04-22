package com.example.BankManagement.exception;

public class ValidationErrors extends RuntimeException {
    public ValidationErrors(String message) {
        super(message);
    }
}
