package com.example.assignment1.domain;

import java.math.BigDecimal;

public class TransactionRecord {
    private int accountNumber;
    private BigDecimal amount;

    public TransactionRecord() { } // JAXB needs a no-arg ctor

    public TransactionRecord(int accountNumber, BigDecimal amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public int getAccountNumber() { return accountNumber; }
    public void setAccountNumber(int accountNumber) { this.accountNumber = accountNumber; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    @Override
    public String toString() {
        return accountNumber + " " + amount;
    }
}

