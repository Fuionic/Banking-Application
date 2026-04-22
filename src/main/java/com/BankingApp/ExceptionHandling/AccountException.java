package com.BankingApp.ExceptionHandling;

public class AccountException extends RuntimeException {
    public AccountException(String message) {
        super(message);
    }
}
